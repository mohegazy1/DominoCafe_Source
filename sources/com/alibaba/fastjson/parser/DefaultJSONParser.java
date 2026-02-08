package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.FieldTypeResolver;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class DefaultJSONParser implements Closeable {
    public static final int NONE = 0;
    public static final int NeedToResolve = 1;
    public static final int TypeNameRedirect = 2;
    public ParserConfig config;
    protected ParseContext contex;
    private ParseContext[] contextArray;
    private int contextArrayIndex;
    private DateFormat dateFormat;
    private String dateFormatPattern;
    protected List<ExtraProcessor> extraProcessors;
    protected List<ExtraTypeProvider> extraTypeProviders;
    public FieldTypeResolver fieldTypeResolver;
    public final JSONLexer lexer;
    public int resolveStatus;
    private List<ResolveTask> resolveTaskList;
    public final SymbolTable symbolTable;

    public String getDateFomartPattern() {
        return this.dateFormatPattern;
    }

    public DateFormat getDateFormat() {
        if (this.dateFormat == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.dateFormatPattern, this.lexer.locale);
            this.dateFormat = simpleDateFormat;
            simpleDateFormat.setTimeZone(this.lexer.timeZone);
        }
        return this.dateFormat;
    }

    public void setDateFormat(String str) {
        this.dateFormatPattern = str;
        this.dateFormat = null;
    }

    public void setDateFomrat(DateFormat dateFormat) {
        this.dateFormat = dateFormat;
    }

    public DefaultJSONParser(String str) {
        this(str, ParserConfig.global, JSON.DEFAULT_PARSER_FEATURE);
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig) {
        this(new JSONLexer(str, JSON.DEFAULT_PARSER_FEATURE), parserConfig);
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig, int i) {
        this(new JSONLexer(str, i), parserConfig);
    }

    public DefaultJSONParser(char[] cArr, int i, ParserConfig parserConfig, int i2) {
        this(new JSONLexer(cArr, i, i2), parserConfig);
    }

    public DefaultJSONParser(JSONLexer jSONLexer) {
        this(jSONLexer, ParserConfig.global);
    }

    public DefaultJSONParser(JSONLexer jSONLexer, ParserConfig parserConfig) {
        this.dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
        this.contextArrayIndex = 0;
        this.resolveStatus = 0;
        this.extraTypeProviders = null;
        this.extraProcessors = null;
        this.fieldTypeResolver = null;
        this.lexer = jSONLexer;
        this.config = parserConfig;
        this.symbolTable = parserConfig.symbolTable;
        char c = jSONLexer.ch;
        char c2 = JSONLexer.EOI;
        if (c == '{') {
            int i = jSONLexer.bp + 1;
            jSONLexer.bp = i;
            jSONLexer.ch = i < jSONLexer.len ? jSONLexer.text.charAt(i) : c2;
            jSONLexer.token = 12;
            return;
        }
        if (jSONLexer.ch == '[') {
            int i2 = jSONLexer.bp + 1;
            jSONLexer.bp = i2;
            jSONLexer.ch = i2 < jSONLexer.len ? jSONLexer.text.charAt(i2) : c2;
            jSONLexer.token = 14;
            return;
        }
        jSONLexer.nextToken();
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0280, code lost:
    
        r3.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0287, code lost:
    
        if (r3.token != 13) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0289, code lost:
    
        r3.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x028c, code lost:
    
        r0 = r19.config.getDeserializer(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0294, code lost:
    
        if ((r0 instanceof com.alibaba.fastjson.parser.JavaBeanDeserializer) == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0296, code lost:
    
        r16 = ((com.alibaba.fastjson.parser.JavaBeanDeserializer) r0).createInstance((com.alibaba.fastjson.parser.DefaultJSONParser) r19, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x029f, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02a1, code lost:
    
        if (r16 != null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02a5, code lost:
    
        if (r7 != java.lang.Cloneable.class) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02a7, code lost:
    
        r16 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02b3, code lost:
    
        if ("java.util.Collections$EmptyMap".equals(r5) == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02b5, code lost:
    
        r16 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02ba, code lost:
    
        r16 = r7.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02be, code lost:
    
        if (r13 != false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02c0, code lost:
    
        r19.contex = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02c2, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02c3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02cb, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02cc, code lost:
    
        r19.resolveStatus = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02d1, code lost:
    
        if (r19.contex == null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02d5, code lost:
    
        if ((r21 instanceof java.lang.Integer) != false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02d7, code lost:
    
        popContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02de, code lost:
    
        if (r20.size() <= 0) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02e0, code lost:
    
        r0 = com.alibaba.fastjson.util.TypeUtils.cast((java.lang.Object) r20, (java.lang.Class<java.lang.Object>) r7, r19.config);
        parseObject(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02e9, code lost:
    
        if (r13 != false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02eb, code lost:
    
        r19.contex = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02ed, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02ee, code lost:
    
        r0 = r19.config.getDeserializer(r7).deserialze(r19, r7, r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02f8, code lost:
    
        if (r13 != false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02fa, code lost:
    
        r19.contex = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02fc, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0215 A[Catch: all -> 0x06c6, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0250 A[Catch: all -> 0x06c6, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x025b A[Catch: all -> 0x06c6, TRY_ENTER, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03de A[Catch: all -> 0x06c6, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04e8 A[Catch: all -> 0x06c6, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04f7 A[Catch: all -> 0x06c6, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0500 A[Catch: all -> 0x06c6, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0504 A[Catch: all -> 0x06c6, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0509 A[Catch: all -> 0x06c6, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0590 A[Catch: all -> 0x06c6, TryCatch #0 {all -> 0x06c6, blocks: (B:21:0x0060, B:24:0x006a, B:27:0x0073, B:29:0x007c, B:33:0x008d, B:35:0x0097, B:38:0x009f, B:39:0x00bd, B:111:0x0215, B:115:0x0228, B:131:0x0247, B:134:0x0254, B:137:0x025b, B:139:0x0263, B:141:0x0275, B:143:0x0280, B:145:0x0289, B:146:0x028c, B:148:0x0296, B:153:0x02a7, B:154:0x02ad, B:156:0x02b5, B:157:0x02ba, B:162:0x02c4, B:163:0x02cb, B:164:0x02cc, B:166:0x02d3, B:168:0x02d7, B:169:0x02da, B:171:0x02e0, B:175:0x02ee, B:181:0x0302, B:183:0x030a, B:185:0x0311, B:187:0x0320, B:189:0x0324, B:191:0x032a, B:194:0x032f, B:196:0x0333, B:216:0x0385, B:218:0x0389, B:222:0x0393, B:223:0x03ab, B:198:0x033a, B:200:0x0342, B:202:0x0346, B:203:0x0349, B:204:0x0355, B:207:0x035e, B:209:0x0362, B:210:0x0365, B:212:0x0369, B:213:0x036d, B:214:0x0379, B:224:0x03ac, B:225:0x03c8, B:228:0x03cd, B:234:0x03de, B:236:0x03e4, B:238:0x03f0, B:239:0x03f6, B:241:0x03fb, B:332:0x057d, B:336:0x0587, B:339:0x0590, B:343:0x05a3, B:342:0x059d, B:347:0x05af, B:351:0x05c2, B:353:0x05cb, B:357:0x05de, B:374:0x0626, B:356:0x05d8, B:360:0x05e9, B:364:0x05fc, B:363:0x05f6, B:367:0x0607, B:371:0x061a, B:370:0x0614, B:372:0x0621, B:350:0x05bc, B:378:0x0630, B:379:0x0648, B:242:0x03ff, B:249:0x040f, B:253:0x041e, B:257:0x0435, B:259:0x0446, B:261:0x044d, B:263:0x0451, B:270:0x0463, B:271:0x047b, B:260:0x044a, B:256:0x042f, B:274:0x0480, B:278:0x0493, B:280:0x04a4, B:284:0x04b8, B:286:0x04be, B:289:0x04c4, B:291:0x04ce, B:293:0x04d6, B:297:0x04e8, B:300:0x04f0, B:301:0x04f2, B:303:0x04f7, B:305:0x0500, B:308:0x0509, B:309:0x050c, B:311:0x0512, B:313:0x0519, B:320:0x0526, B:321:0x053e, B:306:0x0504, B:281:0x04af, B:277:0x048d, B:324:0x0545, B:326:0x0551, B:329:0x0564, B:331:0x0570, B:380:0x0649, B:382:0x065a, B:383:0x065e, B:385:0x0667, B:390:0x0673, B:393:0x067b, B:394:0x0693, B:114:0x0222, B:133:0x0250, B:44:0x00c7, B:48:0x00da, B:47:0x00d4, B:54:0x00ed, B:56:0x00f6, B:58:0x0100, B:59:0x0103, B:62:0x0108, B:63:0x011e, B:64:0x011f, B:65:0x0137, B:76:0x014c, B:77:0x0152, B:79:0x0157, B:82:0x0164, B:83:0x0168, B:86:0x016e, B:87:0x0188, B:80:0x015c, B:88:0x0189, B:89:0x01a3, B:95:0x01ad, B:97:0x01b6, B:100:0x01c5, B:101:0x01cb, B:102:0x01e9, B:103:0x01ea, B:104:0x0202, B:105:0x0203, B:107:0x020c, B:395:0x0694, B:396:0x06ac, B:397:0x06ad, B:398:0x06c5), top: B:403:0x0060, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0512 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x05ab A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.alibaba.fastjson.parser.DefaultJSONParser] */
    /* JADX WARN: Type inference failed for: r6v84, types: [java.util.Date] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object parseObject(java.util.Map r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 1740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.parseObject(java.util.Map, java.lang.Object):java.lang.Object");
    }

    public <T> T parseObject(Class<T> cls) {
        return (T) parseObject(cls, (Object) null);
    }

    public <T> T parseObject(Type type) {
        return (T) parseObject(type, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T parseObject(Type type, Object obj) {
        if (this.lexer.token == 8) {
            this.lexer.nextToken();
            return null;
        }
        if (this.lexer.token == 4) {
            if (type == byte[].class) {
                T t = (T) this.lexer.bytesValue();
                this.lexer.nextToken();
                return t;
            }
            if (type == char[].class) {
                String strStringVal = this.lexer.stringVal();
                this.lexer.nextToken();
                return (T) strStringVal.toCharArray();
            }
        }
        try {
            return (T) this.config.getDeserializer(type).deserialze(this, type, obj);
        } catch (JSONException e) {
            throw e;
        } catch (Exception e2) {
            throw new JSONException(e2.getMessage(), e2);
        }
    }

    public <T> List<T> parseArray(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        parseArray((Class<?>) cls, (Collection) arrayList);
        return arrayList;
    }

    public void parseArray(Class<?> cls, Collection collection) {
        parseArray((Type) cls, collection);
    }

    public void parseArray(Type type, Collection collection) {
        parseArray(type, collection, null);
    }

    public void parseArray(Type type, Collection collection, Object obj) {
        ObjectDeserializer deserializer;
        String strStringVal;
        if (this.lexer.token == 21 || this.lexer.token == 22) {
            this.lexer.nextToken();
        }
        if (this.lexer.token != 14) {
            throw new JSONException("exepct '[', but " + JSONToken.name(this.lexer.token) + ", " + this.lexer.info());
        }
        if (Integer.TYPE == type) {
            deserializer = IntegerCodec.instance;
            this.lexer.nextToken(2);
        } else if (String.class == type) {
            deserializer = StringCodec.instance;
            this.lexer.nextToken(4);
        } else {
            deserializer = this.config.getDeserializer(type);
            this.lexer.nextToken(12);
        }
        ParseContext parseContext = this.contex;
        if (!this.lexer.disableCircularReferenceDetect) {
            setContext(this.contex, collection, obj);
        }
        int i = 0;
        while (true) {
            try {
                if ((this.lexer.features & Feature.AllowArbitraryCommas.mask) != 0) {
                    while (this.lexer.token == 16) {
                        this.lexer.nextToken();
                    }
                }
                if (this.lexer.token != 15) {
                    Object objDeserialze = null;
                    String string = null;
                    if (Integer.TYPE == type) {
                        collection.add(IntegerCodec.instance.deserialze(this, null, null));
                    } else if (String.class == type) {
                        if (this.lexer.token == 4) {
                            strStringVal = this.lexer.stringVal();
                            this.lexer.nextToken(16);
                        } else {
                            Object obj2 = parse();
                            if (obj2 != null) {
                                string = obj2.toString();
                            }
                            strStringVal = string;
                        }
                        collection.add(strStringVal);
                    } else {
                        if (this.lexer.token == 8) {
                            this.lexer.nextToken();
                        } else {
                            objDeserialze = deserializer.deserialze(this, type, Integer.valueOf(i));
                        }
                        collection.add(objDeserialze);
                        if (this.resolveStatus == 1) {
                            checkListResolve(collection);
                        }
                    }
                    if (this.lexer.token == 16) {
                        this.lexer.nextToken();
                    }
                    i++;
                } else {
                    this.contex = parseContext;
                    this.lexer.nextToken(16);
                    return;
                }
            } catch (Throwable th) {
                this.contex = parseContext;
                throw th;
            }
        }
    }

    public Object[] parseArray(Type[] typeArr) {
        Object objCast;
        Class<?> componentType;
        boolean zIsArray;
        int i = 8;
        if (this.lexer.token == 8) {
            this.lexer.nextToken(16);
            return null;
        }
        if (this.lexer.token != 14) {
            throw new JSONException("syntax error, " + this.lexer.info());
        }
        Object[] objArr = new Object[typeArr.length];
        if (typeArr.length == 0) {
            this.lexer.nextToken(15);
            if (this.lexer.token != 15) {
                throw new JSONException("syntax error, " + this.lexer.info());
            }
            this.lexer.nextToken(16);
            return new Object[0];
        }
        this.lexer.nextToken(2);
        int i2 = 0;
        while (i2 < typeArr.length) {
            if (this.lexer.token == i) {
                this.lexer.nextToken(16);
                objCast = null;
            } else {
                Type type = typeArr[i2];
                if (type == Integer.TYPE || type == Integer.class) {
                    if (this.lexer.token == 2) {
                        objCast = Integer.valueOf(this.lexer.intValue());
                        this.lexer.nextToken(16);
                    } else {
                        objCast = TypeUtils.cast(parse(), type, this.config);
                    }
                } else if (type == String.class) {
                    if (this.lexer.token == 4) {
                        objCast = this.lexer.stringVal();
                        this.lexer.nextToken(16);
                    } else {
                        objCast = TypeUtils.cast(parse(), type, this.config);
                    }
                } else {
                    if (i2 == typeArr.length - 1 && (type instanceof Class)) {
                        Class cls = (Class) type;
                        zIsArray = cls.isArray();
                        componentType = cls.getComponentType();
                    } else {
                        componentType = null;
                        zIsArray = false;
                    }
                    if (zIsArray && this.lexer.token != 14) {
                        ArrayList arrayList = new ArrayList();
                        ObjectDeserializer deserializer = this.config.getDeserializer(componentType);
                        if (this.lexer.token != 15) {
                            while (true) {
                                arrayList.add(deserializer.deserialze(this, type, null));
                                if (this.lexer.token != 16) {
                                    break;
                                }
                                this.lexer.nextToken(12);
                            }
                            if (this.lexer.token != 15) {
                                throw new JSONException("syntax error, " + this.lexer.info());
                            }
                        }
                        objCast = TypeUtils.cast(arrayList, type, this.config);
                    } else {
                        objCast = this.config.getDeserializer(type).deserialze(this, type, null);
                    }
                }
            }
            objArr[i2] = objCast;
            if (this.lexer.token == 15) {
                break;
            }
            if (this.lexer.token != 16) {
                throw new JSONException("syntax error, " + this.lexer.info());
            }
            if (i2 == typeArr.length - 1) {
                this.lexer.nextToken(15);
            } else {
                this.lexer.nextToken(2);
            }
            i2++;
            i = 8;
        }
        if (this.lexer.token != 15) {
            throw new JSONException("syntax error, " + this.lexer.info());
        }
        this.lexer.nextToken(16);
        return objArr;
    }

    public void parseObject(Object obj) {
        Object objDeserialze;
        Class<?> cls = obj.getClass();
        ObjectDeserializer deserializer = this.config.getDeserializer(cls);
        JavaBeanDeserializer javaBeanDeserializer = deserializer instanceof JavaBeanDeserializer ? (JavaBeanDeserializer) deserializer : null;
        if (this.lexer.token != 12 && this.lexer.token != 16) {
            throw new JSONException("syntax error, expect {, actual " + this.lexer.tokenName());
        }
        while (true) {
            String strScanSymbol = this.lexer.scanSymbol(this.symbolTable);
            if (strScanSymbol == null) {
                if (this.lexer.token == 13) {
                    this.lexer.nextToken(16);
                    return;
                } else if (this.lexer.token != 16 || (this.lexer.features & Feature.AllowArbitraryCommas.mask) == 0) {
                }
            }
            FieldDeserializer fieldDeserializer = javaBeanDeserializer != null ? javaBeanDeserializer.getFieldDeserializer(strScanSymbol) : null;
            if (fieldDeserializer == null) {
                if ((this.lexer.features & Feature.IgnoreNotMatch.mask) == 0) {
                    throw new JSONException("setter not found, class " + cls.getName() + ", property " + strScanSymbol);
                }
                this.lexer.nextTokenWithChar(':');
                parse();
                if (this.lexer.token == 13) {
                    this.lexer.nextToken();
                    return;
                }
            } else {
                Class<?> cls2 = fieldDeserializer.fieldInfo.fieldClass;
                Type type = fieldDeserializer.fieldInfo.fieldType;
                if (cls2 == Integer.TYPE) {
                    this.lexer.nextTokenWithChar(':');
                    objDeserialze = IntegerCodec.instance.deserialze(this, type, null);
                } else if (cls2 == String.class) {
                    this.lexer.nextTokenWithChar(':');
                    objDeserialze = parseString();
                } else if (cls2 == Long.TYPE) {
                    this.lexer.nextTokenWithChar(':');
                    objDeserialze = IntegerCodec.instance.deserialze(this, type, null);
                } else {
                    ObjectDeserializer deserializer2 = this.config.getDeserializer(cls2, type);
                    this.lexer.nextTokenWithChar(':');
                    objDeserialze = deserializer2.deserialze(this, type, null);
                }
                fieldDeserializer.setValue(obj, objDeserialze);
                if (this.lexer.token != 16 && this.lexer.token == 13) {
                    this.lexer.nextToken(16);
                    return;
                }
            }
        }
    }

    public Object parseArrayWithType(Type type) {
        if (this.lexer.token == 8) {
            this.lexer.nextToken();
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        if (actualTypeArguments.length != 1) {
            throw new JSONException("not support type " + type);
        }
        Type type2 = actualTypeArguments[0];
        if (type2 instanceof Class) {
            ArrayList arrayList = new ArrayList();
            parseArray((Class<?>) type2, (Collection) arrayList);
            return arrayList;
        }
        if (type2 instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type2;
            Type type3 = wildcardType.getUpperBounds()[0];
            if (Object.class.equals(type3)) {
                if (wildcardType.getLowerBounds().length == 0) {
                    return parse();
                }
                throw new JSONException("not support type : " + type);
            }
            ArrayList arrayList2 = new ArrayList();
            parseArray((Class<?>) type3, (Collection) arrayList2);
            return arrayList2;
        }
        if (type2 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type2;
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length != 1) {
                throw new JSONException("not support : " + typeVariable);
            }
            Type type4 = bounds[0];
            if (type4 instanceof Class) {
                ArrayList arrayList3 = new ArrayList();
                parseArray((Class<?>) type4, (Collection) arrayList3);
                return arrayList3;
            }
        }
        if (type2 instanceof ParameterizedType) {
            ArrayList arrayList4 = new ArrayList();
            parseArray((ParameterizedType) type2, arrayList4);
            return arrayList4;
        }
        throw new JSONException("TODO : " + type);
    }

    protected void checkListResolve(Collection collection) {
        if (collection instanceof List) {
            ResolveTask lastResolveTask = getLastResolveTask();
            lastResolveTask.fieldDeserializer = new ResolveFieldDeserializer(this, (List) collection, collection.size() - 1);
            lastResolveTask.ownerContext = this.contex;
            this.resolveStatus = 0;
            return;
        }
        ResolveTask lastResolveTask2 = getLastResolveTask();
        lastResolveTask2.fieldDeserializer = new ResolveFieldDeserializer(collection);
        lastResolveTask2.ownerContext = this.contex;
        this.resolveStatus = 0;
    }

    protected void checkMapResolve(Map map, Object obj) {
        ResolveFieldDeserializer resolveFieldDeserializer = new ResolveFieldDeserializer(map, obj);
        ResolveTask lastResolveTask = getLastResolveTask();
        lastResolveTask.fieldDeserializer = resolveFieldDeserializer;
        lastResolveTask.ownerContext = this.contex;
        this.resolveStatus = 0;
    }

    public Object parseObject(Map map) {
        return parseObject(map, (Object) null);
    }

    public JSONObject parseObject() {
        return (JSONObject) parseObject((this.lexer.features & Feature.OrderedField.mask) != 0 ? new JSONObject(new LinkedHashMap()) : new JSONObject(), (Object) null);
    }

    public final void parseArray(Collection collection) {
        parseArray(collection, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0204 A[Catch: all -> 0x027d, TryCatch #0 {all -> 0x027d, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:24:0x0067, B:33:0x008b, B:35:0x0091, B:37:0x009f, B:41:0x00b7, B:43:0x00c0, B:46:0x00c8, B:40:0x00af, B:48:0x00d0, B:52:0x00e8, B:54:0x00f1, B:55:0x00f4, B:51:0x00e0, B:59:0x00fe, B:60:0x0103, B:62:0x0109, B:64:0x0114, B:85:0x0143, B:115:0x0212, B:117:0x0219, B:118:0x021c, B:120:0x0222, B:122:0x0228, B:127:0x023c, B:130:0x024c, B:134:0x0268, B:133:0x0260, B:135:0x026b, B:87:0x014b, B:91:0x0155, B:92:0x0162, B:93:0x016a, B:94:0x0171, B:95:0x0172, B:97:0x017f, B:99:0x018f, B:98:0x018a, B:100:0x0198, B:101:0x01a0, B:102:0x01aa, B:103:0x01b4, B:105:0x01cc, B:107:0x01d7, B:108:0x01dd, B:109:0x01e2, B:111:0x01ef, B:113:0x01fe, B:112:0x01f7, B:114:0x0204, B:23:0x005f, B:25:0x006e, B:27:0x0075, B:30:0x0082), top: B:145:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0219 A[Catch: all -> 0x027d, TryCatch #0 {all -> 0x027d, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:24:0x0067, B:33:0x008b, B:35:0x0091, B:37:0x009f, B:41:0x00b7, B:43:0x00c0, B:46:0x00c8, B:40:0x00af, B:48:0x00d0, B:52:0x00e8, B:54:0x00f1, B:55:0x00f4, B:51:0x00e0, B:59:0x00fe, B:60:0x0103, B:62:0x0109, B:64:0x0114, B:85:0x0143, B:115:0x0212, B:117:0x0219, B:118:0x021c, B:120:0x0222, B:122:0x0228, B:127:0x023c, B:130:0x024c, B:134:0x0268, B:133:0x0260, B:135:0x026b, B:87:0x014b, B:91:0x0155, B:92:0x0162, B:93:0x016a, B:94:0x0171, B:95:0x0172, B:97:0x017f, B:99:0x018f, B:98:0x018a, B:100:0x0198, B:101:0x01a0, B:102:0x01aa, B:103:0x01b4, B:105:0x01cc, B:107:0x01d7, B:108:0x01dd, B:109:0x01e2, B:111:0x01ef, B:113:0x01fe, B:112:0x01f7, B:114:0x0204, B:23:0x005f, B:25:0x006e, B:27:0x0075, B:30:0x0082), top: B:145:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0222 A[Catch: all -> 0x027d, TryCatch #0 {all -> 0x027d, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:24:0x0067, B:33:0x008b, B:35:0x0091, B:37:0x009f, B:41:0x00b7, B:43:0x00c0, B:46:0x00c8, B:40:0x00af, B:48:0x00d0, B:52:0x00e8, B:54:0x00f1, B:55:0x00f4, B:51:0x00e0, B:59:0x00fe, B:60:0x0103, B:62:0x0109, B:64:0x0114, B:85:0x0143, B:115:0x0212, B:117:0x0219, B:118:0x021c, B:120:0x0222, B:122:0x0228, B:127:0x023c, B:130:0x024c, B:134:0x0268, B:133:0x0260, B:135:0x026b, B:87:0x014b, B:91:0x0155, B:92:0x0162, B:93:0x016a, B:94:0x0171, B:95:0x0172, B:97:0x017f, B:99:0x018f, B:98:0x018a, B:100:0x0198, B:101:0x01a0, B:102:0x01aa, B:103:0x01b4, B:105:0x01cc, B:107:0x01d7, B:108:0x01dd, B:109:0x01e2, B:111:0x01ef, B:113:0x01fe, B:112:0x01f7, B:114:0x0204, B:23:0x005f, B:25:0x006e, B:27:0x0075, B:30:0x0082), top: B:145:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103 A[Catch: all -> 0x027d, TryCatch #0 {all -> 0x027d, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:24:0x0067, B:33:0x008b, B:35:0x0091, B:37:0x009f, B:41:0x00b7, B:43:0x00c0, B:46:0x00c8, B:40:0x00af, B:48:0x00d0, B:52:0x00e8, B:54:0x00f1, B:55:0x00f4, B:51:0x00e0, B:59:0x00fe, B:60:0x0103, B:62:0x0109, B:64:0x0114, B:85:0x0143, B:115:0x0212, B:117:0x0219, B:118:0x021c, B:120:0x0222, B:122:0x0228, B:127:0x023c, B:130:0x024c, B:134:0x0268, B:133:0x0260, B:135:0x026b, B:87:0x014b, B:91:0x0155, B:92:0x0162, B:93:0x016a, B:94:0x0171, B:95:0x0172, B:97:0x017f, B:99:0x018f, B:98:0x018a, B:100:0x0198, B:101:0x01a0, B:102:0x01aa, B:103:0x01b4, B:105:0x01cc, B:107:0x01d7, B:108:0x01dd, B:109:0x01e2, B:111:0x01ef, B:113:0x01fe, B:112:0x01f7, B:114:0x0204, B:23:0x005f, B:25:0x006e, B:27:0x0075, B:30:0x0082), top: B:145:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0109 A[Catch: all -> 0x027d, TryCatch #0 {all -> 0x027d, blocks: (B:12:0x002a, B:15:0x003e, B:20:0x004f, B:24:0x0067, B:33:0x008b, B:35:0x0091, B:37:0x009f, B:41:0x00b7, B:43:0x00c0, B:46:0x00c8, B:40:0x00af, B:48:0x00d0, B:52:0x00e8, B:54:0x00f1, B:55:0x00f4, B:51:0x00e0, B:59:0x00fe, B:60:0x0103, B:62:0x0109, B:64:0x0114, B:85:0x0143, B:115:0x0212, B:117:0x0219, B:118:0x021c, B:120:0x0222, B:122:0x0228, B:127:0x023c, B:130:0x024c, B:134:0x0268, B:133:0x0260, B:135:0x026b, B:87:0x014b, B:91:0x0155, B:92:0x0162, B:93:0x016a, B:94:0x0171, B:95:0x0172, B:97:0x017f, B:99:0x018f, B:98:0x018a, B:100:0x0198, B:101:0x01a0, B:102:0x01aa, B:103:0x01b4, B:105:0x01cc, B:107:0x01d7, B:108:0x01dd, B:109:0x01e2, B:111:0x01ef, B:113:0x01fe, B:112:0x01f7, B:114:0x0204, B:23:0x005f, B:25:0x006e, B:27:0x0075, B:30:0x0082), top: B:145:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void parseArray(java.util.Collection r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.parseArray(java.util.Collection, java.lang.Object):void");
    }

    protected void addResolveTask(ResolveTask resolveTask) {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        this.resolveTaskList.add(resolveTask);
    }

    protected ResolveTask getLastResolveTask() {
        return this.resolveTaskList.get(r0.size() - 1);
    }

    public List<ExtraProcessor> getExtraProcessors() {
        if (this.extraProcessors == null) {
            this.extraProcessors = new ArrayList(2);
        }
        return this.extraProcessors;
    }

    public List<ExtraTypeProvider> getExtraTypeProviders() {
        if (this.extraTypeProviders == null) {
            this.extraTypeProviders = new ArrayList(2);
        }
        return this.extraTypeProviders;
    }

    public void setContext(ParseContext parseContext) {
        if (this.lexer.disableCircularReferenceDetect) {
            return;
        }
        this.contex = parseContext;
    }

    protected void popContext() {
        this.contex = this.contex.parent;
        ParseContext[] parseContextArr = this.contextArray;
        int i = this.contextArrayIndex;
        parseContextArr[i - 1] = null;
        this.contextArrayIndex = i - 1;
    }

    protected ParseContext setContext(ParseContext parseContext, Object obj, Object obj2) {
        if (this.lexer.disableCircularReferenceDetect) {
            return null;
        }
        this.contex = new ParseContext(parseContext, obj, obj2);
        int i = this.contextArrayIndex;
        this.contextArrayIndex = i + 1;
        ParseContext[] parseContextArr = this.contextArray;
        if (parseContextArr == null) {
            this.contextArray = new ParseContext[8];
        } else if (i >= parseContextArr.length) {
            ParseContext[] parseContextArr2 = new ParseContext[(parseContextArr.length * 3) / 2];
            System.arraycopy(parseContextArr, 0, parseContextArr2, 0, parseContextArr.length);
            this.contextArray = parseContextArr2;
        }
        ParseContext[] parseContextArr3 = this.contextArray;
        ParseContext parseContext2 = this.contex;
        parseContextArr3[i] = parseContext2;
        return parseContext2;
    }

    public Object parse() {
        return parse(null);
    }

    public Object parse(Object obj) {
        int i = this.lexer.token;
        if (i == 2) {
            Number numberIntegerValue = this.lexer.integerValue();
            this.lexer.nextToken();
            return numberIntegerValue;
        }
        if (i == 3) {
            Number numberDecimalValue = this.lexer.decimalValue((this.lexer.features & Feature.UseBigDecimal.mask) != 0);
            this.lexer.nextToken();
            return numberDecimalValue;
        }
        if (i == 4) {
            String strStringVal = this.lexer.stringVal();
            this.lexer.nextToken(16);
            if ((this.lexer.features & Feature.AllowISO8601DateFormat.mask) != 0) {
                JSONLexer jSONLexer = new JSONLexer(strStringVal);
                try {
                    if (jSONLexer.scanISO8601DateIfMatch(true)) {
                        return jSONLexer.calendar.getTime();
                    }
                } finally {
                    jSONLexer.close();
                }
            }
            return strStringVal;
        }
        if (i == 12) {
            return parseObject((this.lexer.features & Feature.OrderedField.mask) != 0 ? new JSONObject(new LinkedHashMap()) : new JSONObject(), obj);
        }
        if (i == 14) {
            JSONArray jSONArray = new JSONArray();
            parseArray(jSONArray, obj);
            return jSONArray;
        }
        switch (i) {
            case 6:
                this.lexer.nextToken(16);
                return Boolean.TRUE;
            case 7:
                this.lexer.nextToken(16);
                return Boolean.FALSE;
            case 8:
                break;
            case 9:
                this.lexer.nextToken(18);
                if (this.lexer.token != 18) {
                    throw new JSONException("syntax error, " + this.lexer.info());
                }
                this.lexer.nextToken(10);
                accept(10);
                long jLongValue = this.lexer.integerValue().longValue();
                accept(2);
                accept(11);
                return new Date(jLongValue);
            default:
                switch (i) {
                    case 20:
                        if (this.lexer.isBlankInput()) {
                            return null;
                        }
                        throw new JSONException("syntax error, " + this.lexer.info());
                    case 21:
                        this.lexer.nextToken();
                        HashSet hashSet = new HashSet();
                        parseArray(hashSet, obj);
                        return hashSet;
                    case 22:
                        this.lexer.nextToken();
                        TreeSet treeSet = new TreeSet();
                        parseArray(treeSet, obj);
                        return treeSet;
                    case 23:
                        break;
                    default:
                        throw new JSONException("syntax error, " + this.lexer.info());
                }
        }
        this.lexer.nextToken();
        return null;
    }

    public void config(Feature feature, boolean z) {
        this.lexer.config(feature, z);
    }

    public final void accept(int i) {
        if (this.lexer.token == i) {
            this.lexer.nextToken();
            return;
        }
        throw new JSONException("syntax error, expect " + JSONToken.name(i) + ", actual " + JSONToken.name(this.lexer.token));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            if ((this.lexer.features & Feature.AutoCloseSource.mask) != 0 && this.lexer.token != 20) {
                throw new JSONException("not close json text, token : " + JSONToken.name(this.lexer.token));
            }
        } finally {
            this.lexer.close();
        }
    }

    public void handleResovleTask(Object obj) {
        List<ResolveTask> list = this.resolveTaskList;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ResolveTask resolveTask = this.resolveTaskList.get(i);
            FieldDeserializer fieldDeserializer = resolveTask.fieldDeserializer;
            if (fieldDeserializer != null) {
                Object obj2 = null;
                Object obj3 = resolveTask.ownerContext != null ? resolveTask.ownerContext.object : null;
                String str = resolveTask.referenceValue;
                if (str.startsWith("$")) {
                    for (int i2 = 0; i2 < this.contextArrayIndex; i2++) {
                        if (str.equals(this.contextArray[i2].toString())) {
                            obj2 = this.contextArray[i2].object;
                        }
                    }
                } else {
                    obj2 = resolveTask.context.object;
                }
                fieldDeserializer.setValue(obj3, obj2);
            }
        }
    }

    public String parseString() {
        int i = this.lexer.token;
        if (i != 4) {
            if (i == 2) {
                String strNumberString = this.lexer.numberString();
                this.lexer.nextToken(16);
                return strNumberString;
            }
            Object obj = parse();
            if (obj == null) {
                return null;
            }
            return obj.toString();
        }
        String strStringVal = this.lexer.stringVal();
        char c = this.lexer.ch;
        char cCharAt = JSONLexer.EOI;
        if (c == ',') {
            JSONLexer jSONLexer = this.lexer;
            int i2 = jSONLexer.bp + 1;
            jSONLexer.bp = i2;
            JSONLexer jSONLexer2 = this.lexer;
            if (i2 < jSONLexer2.len) {
                cCharAt = this.lexer.text.charAt(i2);
            }
            jSONLexer2.ch = cCharAt;
            this.lexer.token = 16;
        } else if (this.lexer.ch == ']') {
            JSONLexer jSONLexer3 = this.lexer;
            int i3 = jSONLexer3.bp + 1;
            jSONLexer3.bp = i3;
            JSONLexer jSONLexer4 = this.lexer;
            if (i3 < jSONLexer4.len) {
                cCharAt = this.lexer.text.charAt(i3);
            }
            jSONLexer4.ch = cCharAt;
            this.lexer.token = 15;
        } else if (this.lexer.ch == '}') {
            JSONLexer jSONLexer5 = this.lexer;
            int i4 = jSONLexer5.bp + 1;
            jSONLexer5.bp = i4;
            JSONLexer jSONLexer6 = this.lexer;
            if (i4 < jSONLexer6.len) {
                cCharAt = this.lexer.text.charAt(i4);
            }
            jSONLexer6.ch = cCharAt;
            this.lexer.token = 13;
        } else {
            this.lexer.nextToken();
        }
        return strStringVal;
    }

    public static class ResolveTask {
        private final ParseContext context;
        public FieldDeserializer fieldDeserializer;
        public ParseContext ownerContext;
        private final String referenceValue;

        public ResolveTask(ParseContext parseContext, String str) {
            this.context = parseContext;
            this.referenceValue = str;
        }
    }
}
