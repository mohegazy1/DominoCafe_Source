package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class JavaBeanSerializer implements ObjectSerializer {
    protected int features;
    private final FieldSerializer[] getters;
    private final FieldSerializer[] sortedGetters;
    private static final char[] true_chars = {'t', 'r', 'u', 'e'};
    private static final char[] false_chars = {'f', 'a', 'l', 's', 'e'};

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JavaBeanSerializer(Class<?> cls) {
        this(cls, cls.getModifiers(), null, false, true, true, true);
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, cls.getModifiers(), map(strArr), false, true, true, true);
    }

    private static Map<String, String> map(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, str);
        }
        return map;
    }

    public JavaBeanSerializer(Class<?> cls, int i, Map<String, String> map, boolean z, boolean z2, boolean z3, boolean z4) throws SecurityException {
        this.features = 0;
        JSONType jSONType = z2 ? (JSONType) cls.getAnnotation(JSONType.class) : null;
        if (jSONType != null) {
            this.features = SerializerFeature.of(jSONType.serialzeFeatures());
        }
        List<FieldInfo> listComputeGetters = TypeUtils.computeGetters(cls, i, z, jSONType, map, false, z3, z4);
        ArrayList arrayList = new ArrayList();
        Iterator<FieldInfo> it = listComputeGetters.iterator();
        while (it.hasNext()) {
            arrayList.add(new FieldSerializer(it.next()));
        }
        FieldSerializer[] fieldSerializerArr = (FieldSerializer[]) arrayList.toArray(new FieldSerializer[arrayList.size()]);
        this.getters = fieldSerializerArr;
        String[] strArrOrders = jSONType != null ? jSONType.orders() : null;
        if (strArrOrders != null && strArrOrders.length != 0) {
            List<FieldInfo> listComputeGetters2 = TypeUtils.computeGetters(cls, i, z, jSONType, map, true, z3, z4);
            ArrayList arrayList2 = new ArrayList();
            Iterator<FieldInfo> it2 = listComputeGetters2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new FieldSerializer(it2.next()));
            }
            this.sortedGetters = (FieldSerializer[]) arrayList2.toArray(new FieldSerializer[arrayList2.size()]);
            return;
        }
        FieldSerializer[] fieldSerializerArr2 = new FieldSerializer[fieldSerializerArr.length];
        System.arraycopy(fieldSerializerArr, 0, fieldSerializerArr2, 0, fieldSerializerArr.length);
        Arrays.sort(fieldSerializerArr2);
        if (Arrays.equals(fieldSerializerArr2, fieldSerializerArr)) {
            this.sortedGetters = fieldSerializerArr;
        } else {
            this.sortedGetters = fieldSerializerArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01a9 A[Catch: all -> 0x04d7, Exception -> 0x04dd, TryCatch #7 {Exception -> 0x04dd, all -> 0x04d7, blocks: (B:100:0x015e, B:102:0x0179, B:104:0x017d, B:108:0x0184, B:109:0x0188, B:111:0x018e, B:118:0x01a9, B:120:0x01af, B:122:0x01b4, B:135:0x0200, B:137:0x0206, B:146:0x0221, B:147:0x0225, B:149:0x022b, B:160:0x024f, B:162:0x0253, B:164:0x025b, B:166:0x025f, B:167:0x0264, B:169:0x0268, B:170:0x026d, B:171:0x0274, B:173:0x027a, B:178:0x0294, B:180:0x0298, B:182:0x029f, B:184:0x02a3, B:185:0x02a8, B:187:0x02ac, B:188:0x02b1, B:189:0x02b8, B:191:0x02be, B:197:0x02de, B:199:0x02e2, B:206:0x02f6, B:208:0x02fa, B:210:0x02fe, B:212:0x0302, B:214:0x0306, B:216:0x030a, B:223:0x031c, B:225:0x0320, B:227:0x0324, B:218:0x030e, B:220:0x0312, B:231:0x0336, B:233:0x033f, B:235:0x0343, B:236:0x0347, B:237:0x034b, B:239:0x0360, B:243:0x036c, B:244:0x0370, B:248:0x037a, B:249:0x037d, B:252:0x0385, B:254:0x0390, B:256:0x0394, B:258:0x0399, B:262:0x03b9, B:263:0x03c3, B:266:0x03ca, B:270:0x03d4, B:275:0x03e0, B:277:0x03e6, B:279:0x03ea, B:280:0x03ec, B:282:0x03f4, B:284:0x03f8, B:285:0x03fc, B:288:0x040b, B:289:0x0415, B:290:0x0418, B:292:0x041c, B:293:0x0425, B:296:0x042b, B:297:0x0436, B:302:0x0449, B:304:0x0452, B:307:0x045c, B:308:0x0461, B:309:0x0468, B:311:0x046c, B:312:0x0471, B:313:0x0478, B:316:0x047e, B:318:0x0487, B:323:0x049b, B:324:0x04a0, B:325:0x04a5, B:326:0x04b0, B:327:0x04b5, B:328:0x04ba, B:139:0x020d, B:141:0x0211, B:142:0x0216, B:144:0x021a, B:123:0x01c4, B:125:0x01c8, B:126:0x01d4, B:128:0x01d8, B:129:0x01e8, B:130:0x01ef, B:341:0x04f4, B:342:0x04fa, B:344:0x0500, B:349:0x0510, B:351:0x0519, B:354:0x0528, B:356:0x052c, B:357:0x0530), top: B:388:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x040b A[Catch: all -> 0x04d7, Exception -> 0x04dd, TryCatch #7 {Exception -> 0x04dd, all -> 0x04d7, blocks: (B:100:0x015e, B:102:0x0179, B:104:0x017d, B:108:0x0184, B:109:0x0188, B:111:0x018e, B:118:0x01a9, B:120:0x01af, B:122:0x01b4, B:135:0x0200, B:137:0x0206, B:146:0x0221, B:147:0x0225, B:149:0x022b, B:160:0x024f, B:162:0x0253, B:164:0x025b, B:166:0x025f, B:167:0x0264, B:169:0x0268, B:170:0x026d, B:171:0x0274, B:173:0x027a, B:178:0x0294, B:180:0x0298, B:182:0x029f, B:184:0x02a3, B:185:0x02a8, B:187:0x02ac, B:188:0x02b1, B:189:0x02b8, B:191:0x02be, B:197:0x02de, B:199:0x02e2, B:206:0x02f6, B:208:0x02fa, B:210:0x02fe, B:212:0x0302, B:214:0x0306, B:216:0x030a, B:223:0x031c, B:225:0x0320, B:227:0x0324, B:218:0x030e, B:220:0x0312, B:231:0x0336, B:233:0x033f, B:235:0x0343, B:236:0x0347, B:237:0x034b, B:239:0x0360, B:243:0x036c, B:244:0x0370, B:248:0x037a, B:249:0x037d, B:252:0x0385, B:254:0x0390, B:256:0x0394, B:258:0x0399, B:262:0x03b9, B:263:0x03c3, B:266:0x03ca, B:270:0x03d4, B:275:0x03e0, B:277:0x03e6, B:279:0x03ea, B:280:0x03ec, B:282:0x03f4, B:284:0x03f8, B:285:0x03fc, B:288:0x040b, B:289:0x0415, B:290:0x0418, B:292:0x041c, B:293:0x0425, B:296:0x042b, B:297:0x0436, B:302:0x0449, B:304:0x0452, B:307:0x045c, B:308:0x0461, B:309:0x0468, B:311:0x046c, B:312:0x0471, B:313:0x0478, B:316:0x047e, B:318:0x0487, B:323:0x049b, B:324:0x04a0, B:325:0x04a5, B:326:0x04b0, B:327:0x04b5, B:328:0x04ba, B:139:0x020d, B:141:0x0211, B:142:0x0216, B:144:0x021a, B:123:0x01c4, B:125:0x01c8, B:126:0x01d4, B:128:0x01d8, B:129:0x01e8, B:130:0x01ef, B:341:0x04f4, B:342:0x04fa, B:344:0x0500, B:349:0x0510, B:351:0x0519, B:354:0x0528, B:356:0x052c, B:357:0x0530), top: B:388:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0559 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0133  */
    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(com.alibaba.fastjson.serializer.JSONSerializer r35, java.lang.Object r36, java.lang.Object r37, java.lang.reflect.Type r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.JavaBeanSerializer.write(com.alibaba.fastjson.serializer.JSONSerializer, java.lang.Object, java.lang.Object, java.lang.reflect.Type):void");
    }

    public Map<String, Object> getFieldValuesMap(Object obj) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
        }
        return linkedHashMap;
    }
}
