package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessable;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;

/* loaded from: classes.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {
    public final JavaBeanInfo beanInfo;
    private final Class<?> clazz;
    private final FieldDeserializer[] fieldDeserializers;
    private final FieldDeserializer[] sortedFieldDeserializers;

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this(parserConfig, cls, type, JavaBeanInfo.build(cls, cls.getModifiers(), type, false, true, true, true));
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type, JavaBeanInfo javaBeanInfo) {
        this.clazz = cls;
        this.beanInfo = javaBeanInfo;
        this.sortedFieldDeserializers = new FieldDeserializer[javaBeanInfo.sortedFields.length];
        int length = javaBeanInfo.sortedFields.length;
        for (int i = 0; i < length; i++) {
            this.sortedFieldDeserializers[i] = parserConfig.createFieldDeserializer(parserConfig, cls, javaBeanInfo.sortedFields[i]);
        }
        this.fieldDeserializers = new FieldDeserializer[javaBeanInfo.fields.length];
        int length2 = javaBeanInfo.fields.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.fieldDeserializers[i2] = getFieldDeserializer(javaBeanInfo.fields[i2].name);
        }
    }

    protected Object createInstance(DefaultJSONParser defaultJSONParser, Type type) {
        if ((type instanceof Class) && this.clazz.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject((defaultJSONParser.lexer.features & Feature.OrderedField.mask) != 0));
        }
        if (this.beanInfo.defaultConstructor == null) {
            return null;
        }
        try {
            Constructor<?> constructor = this.beanInfo.defaultConstructor;
            Object objNewInstance = this.beanInfo.defaultConstructorParameterSize == 0 ? constructor.newInstance(null) : constructor.newInstance(defaultJSONParser.contex.object);
            if (defaultJSONParser != null && (defaultJSONParser.lexer.features & Feature.InitStringFieldAsEmpty.mask) != 0) {
                for (FieldInfo fieldInfo : this.beanInfo.fields) {
                    if (fieldInfo.fieldClass == String.class) {
                        fieldInfo.set(objNewInstance, "");
                    }
                }
            }
            return objNewInstance;
        } catch (Exception e) {
            throw new JSONException("create instance error, class " + this.clazz.getName(), e);
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, null);
    }

    private <T> T deserialzeArrayMapping(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        Enum enumValueOf;
        String strScanStringValue;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        T t = (T) createInstance(defaultJSONParser, type);
        int length = this.sortedFieldDeserializers.length;
        int i = 0;
        while (i < length) {
            char c = i == length + (-1) ? ']' : ',';
            FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i];
            FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
            Class<?> cls = fieldInfo.fieldClass;
            try {
                if (cls == Integer.TYPE) {
                    int iScanLongValue = (int) jSONLexer.scanLongValue();
                    if (fieldInfo.fieldAccess) {
                        fieldInfo.field.setInt(t, iScanLongValue);
                    } else {
                        fieldDeserializer.setValue(t, new Integer(iScanLongValue));
                    }
                    if (jSONLexer.ch == ',') {
                        int i2 = jSONLexer.bp + 1;
                        jSONLexer.bp = i2;
                        jSONLexer.ch = i2 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i2);
                        jSONLexer.token = 16;
                    } else if (jSONLexer.ch == ']') {
                        int i3 = jSONLexer.bp + 1;
                        jSONLexer.bp = i3;
                        jSONLexer.ch = i3 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i3);
                        jSONLexer.token = 15;
                    } else {
                        jSONLexer.nextToken();
                    }
                } else if (cls == String.class) {
                    if (jSONLexer.ch == '\"') {
                        strScanStringValue = jSONLexer.scanStringValue(Typography.quote);
                    } else if (jSONLexer.ch == 'n' && jSONLexer.text.startsWith("null", jSONLexer.bp)) {
                        jSONLexer.bp += 4;
                        jSONLexer.ch = jSONLexer.bp >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(jSONLexer.bp);
                        strScanStringValue = null;
                    } else {
                        throw new JSONException("not match string. feild : " + obj);
                    }
                    if (fieldInfo.fieldAccess) {
                        fieldInfo.field.set(t, strScanStringValue);
                    } else {
                        fieldDeserializer.setValue(t, strScanStringValue);
                    }
                    if (jSONLexer.ch == ',') {
                        int i4 = jSONLexer.bp + 1;
                        jSONLexer.bp = i4;
                        jSONLexer.ch = i4 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i4);
                        jSONLexer.token = 16;
                    } else if (jSONLexer.ch == ']') {
                        int i5 = jSONLexer.bp + 1;
                        jSONLexer.bp = i5;
                        jSONLexer.ch = i5 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i5);
                        jSONLexer.token = 15;
                    } else {
                        jSONLexer.nextToken();
                    }
                } else {
                    if (cls == Long.TYPE) {
                        long jScanLongValue = jSONLexer.scanLongValue();
                        if (fieldInfo.fieldAccess) {
                            fieldInfo.field.setLong(t, jScanLongValue);
                        } else {
                            fieldDeserializer.setValue(t, new Long(jScanLongValue));
                        }
                        if (jSONLexer.ch == ',') {
                            int i6 = jSONLexer.bp + 1;
                            jSONLexer.bp = i6;
                            jSONLexer.ch = i6 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i6);
                            jSONLexer.token = 16;
                        } else if (jSONLexer.ch == ']') {
                            int i7 = jSONLexer.bp + 1;
                            jSONLexer.bp = i7;
                            jSONLexer.ch = i7 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i7);
                            jSONLexer.token = 15;
                        } else {
                            jSONLexer.nextToken();
                        }
                    } else if (cls == Boolean.TYPE) {
                        boolean zScanBoolean = jSONLexer.scanBoolean();
                        if (fieldInfo.fieldAccess) {
                            fieldInfo.field.setBoolean(t, zScanBoolean);
                        } else {
                            fieldDeserializer.setValue(t, Boolean.valueOf(zScanBoolean));
                        }
                        if (jSONLexer.ch == ',') {
                            int i8 = jSONLexer.bp + 1;
                            jSONLexer.bp = i8;
                            jSONLexer.ch = i8 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i8);
                            jSONLexer.token = 16;
                        } else if (jSONLexer.ch == ']') {
                            int i9 = jSONLexer.bp + 1;
                            jSONLexer.bp = i9;
                            jSONLexer.ch = i9 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i9);
                            jSONLexer.token = 15;
                        } else {
                            jSONLexer.nextToken();
                        }
                    } else if (cls.isEnum()) {
                        char c2 = jSONLexer.ch;
                        if (c2 == '\"') {
                            String strScanSymbol = jSONLexer.scanSymbol(defaultJSONParser.symbolTable);
                            enumValueOf = strScanSymbol == null ? null : Enum.valueOf(cls, strScanSymbol);
                        } else if (c2 >= '0' && c2 <= '9') {
                            enumValueOf = ((EnumDeserializer) ((DefaultFieldDeserializer) fieldDeserializer).getFieldValueDeserilizer(defaultJSONParser.config)).values[(int) jSONLexer.scanLongValue()];
                        } else {
                            throw new JSONException("illegal enum." + jSONLexer.info());
                        }
                        fieldDeserializer.setValue(t, enumValueOf);
                        if (jSONLexer.ch == ',') {
                            int i10 = jSONLexer.bp + 1;
                            jSONLexer.bp = i10;
                            jSONLexer.ch = i10 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i10);
                            jSONLexer.token = 16;
                        } else if (jSONLexer.ch == ']') {
                            int i11 = jSONLexer.bp + 1;
                            jSONLexer.bp = i11;
                            jSONLexer.ch = i11 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i11);
                            jSONLexer.token = 15;
                        } else {
                            jSONLexer.nextToken();
                        }
                    } else if (cls == Date.class && jSONLexer.ch == '1') {
                        fieldDeserializer.setValue(t, new Date(jSONLexer.scanLongValue()));
                        if (jSONLexer.ch == ',') {
                            int i12 = jSONLexer.bp + 1;
                            jSONLexer.bp = i12;
                            jSONLexer.ch = i12 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i12);
                            jSONLexer.token = 16;
                        } else if (jSONLexer.ch == ']') {
                            int i13 = jSONLexer.bp + 1;
                            jSONLexer.bp = i13;
                            jSONLexer.ch = i13 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i13);
                            jSONLexer.token = 15;
                        } else {
                            jSONLexer.nextToken();
                        }
                    } else {
                        if (jSONLexer.ch == '[') {
                            int i14 = jSONLexer.bp + 1;
                            jSONLexer.bp = i14;
                            jSONLexer.ch = i14 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i14);
                            jSONLexer.token = 14;
                        } else if (jSONLexer.ch == '{') {
                            int i15 = jSONLexer.bp + 1;
                            jSONLexer.bp = i15;
                            jSONLexer.ch = i15 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i15);
                            jSONLexer.token = 12;
                        } else {
                            jSONLexer.nextToken();
                        }
                        fieldDeserializer.parseField(defaultJSONParser, t, fieldInfo.fieldType, null);
                        if (c == ']') {
                            if (jSONLexer.token != 15) {
                                throw new JSONException("syntax error");
                            }
                        } else if (c == ',' && jSONLexer.token != 16) {
                            throw new JSONException("syntax error");
                        }
                    }
                    i++;
                }
                i++;
            } catch (IllegalAccessException e) {
                throw new JSONException("set " + fieldInfo.name + "error", e);
            }
        }
        if (jSONLexer.ch == ',') {
            int i16 = jSONLexer.bp + 1;
            jSONLexer.bp = i16;
            jSONLexer.ch = i16 >= jSONLexer.len ? JSONLexer.EOI : jSONLexer.text.charAt(i16);
            jSONLexer.token = 16;
        } else {
            jSONLexer.nextToken();
        }
        return t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:212:0x02fe, code lost:
    
        r12 = (T) r1;
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0319, code lost:
    
        r0 = com.alibaba.fastjson.util.TypeUtils.loadClass(r3, r31.config.defaultClassLoader);
        r0 = (T) r31.config.getDeserializer(r0).deserialze(r31, r0, r33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x032b, code lost:
    
        if (r2 == null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x032d, code lost:
    
        r2.object = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x032f, code lost:
    
        r31.setContext(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0332, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x04b4, code lost:
    
        r2 = r16;
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x04b8, code lost:
    
        if (r12 != null) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x04ba, code lost:
    
        if (r1 != null) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x04bc, code lost:
    
        r1 = (T) createInstance(r31, r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x04c0, code lost:
    
        if (r2 != null) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x04c2, code lost:
    
        r2 = r31.setContext(r14, r1, r33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x04c6, code lost:
    
        if (r2 == null) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x04c8, code lost:
    
        r2.object = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x04ca, code lost:
    
        r31.setContext(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x04cd, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x04ce, code lost:
    
        r0 = r30.fieldDeserializers.length;
        r3 = new java.lang.Object[r0];
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x04d4, code lost:
    
        if (r5 >= r0) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x04d6, code lost:
    
        r3[r5] = r1.get(r30.fieldDeserializers[r5].fieldInfo.name);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x04eb, code lost:
    
        if (r30.beanInfo.creatorConstructor == null) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x04ed, code lost:
    
        r12 = (T) r30.beanInfo.creatorConstructor.newInstance(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x04f6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0515, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create instance error, " + r30.beanInfo.creatorConstructor.toGenericString(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x051a, code lost:
    
        if (r30.beanInfo.factoryMethod == null) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x051c, code lost:
    
        r12 = (T) r30.beanInfo.factoryMethod.invoke(null, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0526, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0545, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create factory method error, " + r30.beanInfo.factoryMethod.toString(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0546, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0547, code lost:
    
        r1 = (T) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x054a, code lost:
    
        if (r2 == null) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x054c, code lost:
    
        r2.object = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x054e, code lost:
    
        r31.setContext(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0551, code lost:
    
        return (T) r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01fb A[Catch: all -> 0x00c6, TryCatch #4 {all -> 0x00c6, blocks: (B:60:0x00bd, B:66:0x00d5, B:71:0x00e4, B:78:0x00f2, B:154:0x01fb, B:156:0x0205, B:158:0x020f, B:335:0x04c2, B:161:0x021a, B:167:0x022f, B:169:0x0237, B:171:0x0243, B:190:0x0295, B:192:0x029c, B:197:0x02ac, B:198:0x02b3, B:173:0x0249, B:175:0x0251, B:177:0x0257, B:178:0x025a, B:179:0x0266, B:182:0x026f, B:184:0x0273, B:185:0x0276, B:187:0x027a, B:188:0x027d, B:189:0x0289, B:199:0x02b4, B:200:0x02ce, B:203:0x02d3, B:205:0x02db, B:207:0x02e8, B:209:0x02f5, B:211:0x02fb, B:214:0x0319, B:219:0x0333, B:220:0x033a, B:224:0x0346, B:226:0x034c, B:228:0x0358, B:81:0x0103, B:85:0x0112, B:90:0x011c, B:95:0x0125, B:100:0x012e, B:102:0x0132, B:104:0x013c, B:106:0x0146, B:107:0x014e, B:112:0x015d, B:115:0x016a, B:118:0x0173, B:121:0x0179, B:125:0x0190, B:129:0x019a, B:132:0x01a8, B:135:0x01ad, B:138:0x01bc, B:141:0x01c1, B:144:0x01d6), top: B:386:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0344 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x034c A[Catch: all -> 0x00c6, TryCatch #4 {all -> 0x00c6, blocks: (B:60:0x00bd, B:66:0x00d5, B:71:0x00e4, B:78:0x00f2, B:154:0x01fb, B:156:0x0205, B:158:0x020f, B:335:0x04c2, B:161:0x021a, B:167:0x022f, B:169:0x0237, B:171:0x0243, B:190:0x0295, B:192:0x029c, B:197:0x02ac, B:198:0x02b3, B:173:0x0249, B:175:0x0251, B:177:0x0257, B:178:0x025a, B:179:0x0266, B:182:0x026f, B:184:0x0273, B:185:0x0276, B:187:0x027a, B:188:0x027d, B:189:0x0289, B:199:0x02b4, B:200:0x02ce, B:203:0x02d3, B:205:0x02db, B:207:0x02e8, B:209:0x02f5, B:211:0x02fb, B:214:0x0319, B:219:0x0333, B:220:0x033a, B:224:0x0346, B:226:0x034c, B:228:0x0358, B:81:0x0103, B:85:0x0112, B:90:0x011c, B:95:0x0125, B:100:0x012e, B:102:0x0132, B:104:0x013c, B:106:0x0146, B:107:0x014e, B:112:0x015d, B:115:0x016a, B:118:0x0173, B:121:0x0179, B:125:0x0190, B:129:0x019a, B:132:0x01a8, B:135:0x01ad, B:138:0x01bc, B:141:0x01c1, B:144:0x01d6), top: B:386:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0358 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #4 {all -> 0x00c6, blocks: (B:60:0x00bd, B:66:0x00d5, B:71:0x00e4, B:78:0x00f2, B:154:0x01fb, B:156:0x0205, B:158:0x020f, B:335:0x04c2, B:161:0x021a, B:167:0x022f, B:169:0x0237, B:171:0x0243, B:190:0x0295, B:192:0x029c, B:197:0x02ac, B:198:0x02b3, B:173:0x0249, B:175:0x0251, B:177:0x0257, B:178:0x025a, B:179:0x0266, B:182:0x026f, B:184:0x0273, B:185:0x0276, B:187:0x027a, B:188:0x027d, B:189:0x0289, B:199:0x02b4, B:200:0x02ce, B:203:0x02d3, B:205:0x02db, B:207:0x02e8, B:209:0x02f5, B:211:0x02fb, B:214:0x0319, B:219:0x0333, B:220:0x033a, B:224:0x0346, B:226:0x034c, B:228:0x0358, B:81:0x0103, B:85:0x0112, B:90:0x011c, B:95:0x0125, B:100:0x012e, B:102:0x0132, B:104:0x013c, B:106:0x0146, B:107:0x014e, B:112:0x015d, B:115:0x016a, B:118:0x0173, B:121:0x0179, B:125:0x0190, B:129:0x019a, B:132:0x01a8, B:135:0x01ad, B:138:0x01bc, B:141:0x01c1, B:144:0x01d6), top: B:386:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0477 A[Catch: all -> 0x0590, TryCatch #0 {all -> 0x0590, blocks: (B:368:0x055e, B:232:0x0365, B:324:0x04a3, B:327:0x04ab, B:329:0x04b1, B:364:0x0553, B:366:0x0559, B:369:0x0573, B:370:0x058f, B:235:0x0376, B:240:0x037f, B:245:0x0388, B:250:0x0391, B:260:0x03b6, B:314:0x046d, B:256:0x039d, B:257:0x03a5, B:258:0x03ad, B:259:0x03b2, B:264:0x03c7, B:269:0x03d1, B:274:0x03da, B:279:0x03e3, B:284:0x03ec, B:285:0x03f3, B:287:0x03f7, B:289:0x03fb, B:290:0x0400, B:291:0x0409, B:293:0x040d, B:295:0x0411, B:296:0x0415, B:297:0x041e, B:299:0x0422, B:301:0x0426, B:302:0x042c, B:303:0x0436, B:305:0x043a, B:307:0x043e, B:308:0x0444, B:313:0x0468, B:311:0x044f, B:312:0x0467, B:317:0x0477, B:319:0x0492, B:321:0x0498), top: B:381:0x055e, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x04ab A[Catch: all -> 0x0590, TryCatch #0 {all -> 0x0590, blocks: (B:368:0x055e, B:232:0x0365, B:324:0x04a3, B:327:0x04ab, B:329:0x04b1, B:364:0x0553, B:366:0x0559, B:369:0x0573, B:370:0x058f, B:235:0x0376, B:240:0x037f, B:245:0x0388, B:250:0x0391, B:260:0x03b6, B:314:0x046d, B:256:0x039d, B:257:0x03a5, B:258:0x03ad, B:259:0x03b2, B:264:0x03c7, B:269:0x03d1, B:274:0x03da, B:279:0x03e3, B:284:0x03ec, B:285:0x03f3, B:287:0x03f7, B:289:0x03fb, B:290:0x0400, B:291:0x0409, B:293:0x040d, B:295:0x0411, B:296:0x0415, B:297:0x041e, B:299:0x0422, B:301:0x0426, B:302:0x042c, B:303:0x0436, B:305:0x043a, B:307:0x043e, B:308:0x0444, B:313:0x0468, B:311:0x044f, B:312:0x0467, B:317:0x0477, B:319:0x0492, B:321:0x0498), top: B:381:0x055e, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x059b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> T deserialze(com.alibaba.fastjson.parser.DefaultJSONParser r31, java.lang.reflect.Type r32, java.lang.Object r33, java.lang.Object r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JavaBeanDeserializer.deserialze(com.alibaba.fastjson.parser.DefaultJSONParser, java.lang.reflect.Type, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    protected FieldDeserializer getFieldDeserializer(String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        if (!this.beanInfo.ordered) {
            int length = this.sortedFieldDeserializers.length - 1;
            while (i <= length) {
                int i2 = (i + length) >>> 1;
                int iCompareTo = this.sortedFieldDeserializers[i2].fieldInfo.name.compareTo(str);
                if (iCompareTo < 0) {
                    i = i2 + 1;
                } else {
                    if (iCompareTo <= 0) {
                        return this.sortedFieldDeserializers[i2];
                    }
                    length = i2 - 1;
                }
            }
            return null;
        }
        while (true) {
            FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
            if (i >= fieldDeserializerArr.length) {
                return null;
            }
            if (fieldDeserializerArr[i].fieldInfo.name.equalsIgnoreCase(str)) {
                return this.sortedFieldDeserializers[i];
            }
            i++;
        }
    }

    private boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map) {
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        FieldDeserializer fieldDeserializer = getFieldDeserializer(str);
        if (fieldDeserializer == null) {
            boolean zStartsWith = str.startsWith("is");
            for (FieldDeserializer fieldDeserializer2 : this.sortedFieldDeserializers) {
                FieldInfo fieldInfo = fieldDeserializer2.fieldInfo;
                Class<?> cls = fieldInfo.fieldClass;
                String str2 = fieldInfo.name;
                if (str2.equalsIgnoreCase(str) || (zStartsWith && ((cls == Boolean.TYPE || cls == Boolean.class) && str2.equalsIgnoreCase(str.substring(2))))) {
                    fieldDeserializer = fieldDeserializer2;
                    break;
                }
            }
        }
        if (fieldDeserializer == null) {
            parseExtra(defaultJSONParser, obj, str);
            return false;
        }
        jSONLexer.nextTokenWithChar(':');
        fieldDeserializer.parseField(defaultJSONParser, obj, type, map);
        return true;
    }

    void parseExtra(DefaultJSONParser defaultJSONParser, Object obj, String str) {
        Object object;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if ((defaultJSONParser.lexer.features & Feature.IgnoreNotMatch.mask) == 0) {
            throw new JSONException("setter not found, class " + this.clazz.getName() + ", property " + str);
        }
        jSONLexer.nextTokenWithChar(':');
        List<ExtraTypeProvider> list = defaultJSONParser.extraTypeProviders;
        Type extraType = null;
        if (list != null) {
            Iterator<ExtraTypeProvider> it = list.iterator();
            while (it.hasNext()) {
                extraType = it.next().getExtraType(obj, str);
            }
        }
        if (extraType == null) {
            object = defaultJSONParser.parse();
        } else {
            object = defaultJSONParser.parseObject(extraType);
        }
        if (obj instanceof ExtraProcessable) {
            ((ExtraProcessable) obj).processExtra(str, object);
            return;
        }
        List<ExtraProcessor> list2 = defaultJSONParser.extraProcessors;
        if (list2 != null) {
            Iterator<ExtraProcessor> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().processExtra(obj, str, object);
            }
        }
    }

    public Object createInstance(Map<String, Object> map, ParserConfig parserConfig) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.beanInfo.creatorConstructor == null) {
            Object objCreateInstance = createInstance((DefaultJSONParser) null, this.clazz);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                FieldDeserializer fieldDeserializer = getFieldDeserializer(entry.getKey());
                if (fieldDeserializer != null) {
                    Object value = entry.getValue();
                    Method method = fieldDeserializer.fieldInfo.method;
                    if (method != null) {
                        method.invoke(objCreateInstance, TypeUtils.cast(value, method.getGenericParameterTypes()[0], parserConfig));
                    } else {
                        fieldDeserializer.fieldInfo.field.set(objCreateInstance, TypeUtils.cast(value, fieldDeserializer.fieldInfo.fieldType, parserConfig));
                    }
                }
            }
            return objCreateInstance;
        }
        FieldInfo[] fieldInfoArr = this.beanInfo.fields;
        int length = fieldInfoArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            objArr[i] = map.get(fieldInfoArr[i].name);
        }
        if (this.beanInfo.creatorConstructor == null) {
            return null;
        }
        try {
            return this.beanInfo.creatorConstructor.newInstance(objArr);
        } catch (Exception e) {
            throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e);
        }
    }
}
