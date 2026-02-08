package com.appsflyer.internal;

import io.agora.rtc2.internal.RtcEngineEvent;
import java.util.Map;

/* loaded from: classes.dex */
public class AFi1hSDK {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static Object AFLogger;
    private static long afInfoLog;
    private static byte[] afRDLog;
    private static byte[] d;
    private static byte[] e;
    private static long force;
    private static int i;
    public static final Map registerClient;
    private static Object unregisterClient;
    private static long v;
    public static final Map valueOf;
    private static int w;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049 A[PHI: r2 r4 r5 r13 r15
      0x0049: PHI (r2v27 int) = (r2v4 int), (r2v28 int) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r4v11 int) = (r4v3 int), (r4v13 int) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r5v42 byte[]) = (r5v0 byte[]), (r5v43 byte[]) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r13v11 int) = (r13v12 int), (r13v13 int) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r15v9 byte[]) = (r15v3 byte[]), (r15v13 byte[]) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038 A[PHI: r2 r4 r5 r13 r15
      0x0038: PHI (r2v5 int) = (r2v4 int), (r2v28 int) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r4v4 int) = (r4v3 int), (r4v13 int) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r5v1 byte[]) = (r5v0 byte[]), (r5v43 byte[]) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r13v2 int) = (r13v14 int), (r13v15 int) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r15v4 byte[]) = (r15v3 byte[]), (r15v13 byte[]) binds: [B:8:0x0036, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(short r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1hSDK.$$c(short, int, int):java.lang.String");
    }

    static void init$0() {
        int i2;
        int i3 = 2 % 2;
        int i4 = $10;
        int i5 = (i4 & 49) + (i4 | 49);
        $11 = i5 % 128;
        if (i5 % 2 == 0) {
            byte[] bArr = new byte[1136];
            System.arraycopy("BÉ|h\u0010ù\u0011\u0000ýþÍ<\u000eò\u0012û\u0004ý\u0013¾9\u0011ò\u0019í\u0004\rüÌ\u00191ò\u0019í\u0004\rüö\u0011ÿ\u0000\ròí$ô\u0005\t\u000e\b\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b&Ë3õô\n\u000b\u0003\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u0016%\u0014ø\u0010ö\u000e\bÞ\u0017\röÿ\u0006\u0015\u0000\u0003ö\f\tÐ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u00162\u0003Ú(\u0006ö\u0002\u000e\n\u0001\u0012Ø(þ\u000eøû\u000eØ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0001\u0012Õ&\u0006ü\u0011Ô(\f\u0001\u0012Ò/ø\u0004á!\u0005\b\u0000â(\f\u0001\u0012Ò!\u0005\b\u0000â(\f8\u0000\u0016ðÑ8\u0000\u0016ðÑú\u0018îÐ>\tÂ\u001b&\u0006üú\u0018îÐ>\tÂIü\u0006÷\b\fú\u0018îÐAø\u0010üÊ()ý\u0004ô\u000b\u0001\u0012ß%\u0000\u0004ø\u0010\u0005\b\u000fø\u0004ý\u0007\u0001\u0005\b\u0000\u0010ù\u0011\u0000ýþÍD\u0007¾\u00176÷\u0006ûÃ5ò\u0010\u0004ù\t\u0002ô\n\u0017í\b\t\u0001\u0010ì\u001eú\u000eôî\tí\u000bú\u0018îÐ>\tÂ\u001e\tù6î\u0005\u000e\u0007ø\t\u0002\u0015\u0000\u0003ö\f\tã\u0018\u0007ûë\u001f\u0006\u0003\u0000\rú\u0018îÐ>\tÂ\u001b&\u0006üí)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\f\u0006\u0007õî\u0006ð\u000b5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ7Í\u0001\u0012á\u0016\u0011ÿ\t\u0000ô\u0005ú\u0018îÐCú\u0012½*\u0000ý\u0001\u0012ß\u0014\u0016÷ú\u0018îÐ>\tÂ\u00176ô\u0003\u0002\u0010ö\u0002è(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u001e(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u0019 \u0016ðë(\u0005\b\u0002â$\u0001öÿ\u000föÿ\u0006å2ú\u0003\u0010ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÓ(\u0005\b\u0002â$\u0001öÿ\u000f\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b(ÉHàô\n\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b&Ë3õô\n\u000b\u0003\u0001\u0012á\u0016\u0014ò\f\nóû\u0001\nöÿ\u0006õ\u0012á\u0016ÿ\u0006î\"\u0001\u0010î\u0007ï\u000bþú\u000eô\u0001\u0012Õ\u0001ú\u0018îÐ>\tÂ\u001b&\u0006üâ$\u0011ó\u0012ú\n\u0007þ\u0006\tøø\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0019$\u0016Ñ&\u0006ü\u0006õ\u0006ã$\u0016\u0001\u0012Ð$\u0014ÿ\u0000\f\u0002ôî\u0014\u0016÷\u0004\nü\u0012ô\u0001\u0012Ò,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nÜ(\u0005\b\u0002â$\u0001öÿ\u000f\u0001\u0012Ý\u001a\u0016ÿÔ,\t\u0001\nú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nØ,\t\u0001\n\u0001\u0012â\u0019\u0014îú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÙ)\u0002ÿ\b\u0002â$\u0001öÿ\u000fþÖ:þôß4\u0003ò\u001bú\u0018îÐ>\tÂ\u0018,\u0006\u0007õÿ\u0004\rü\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u001e(â\u001b\u000b\u0005\u0006\nÎ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐCþ\tÂ\u0017:þôà6ô\u0003\u0002\u0010ú\u0018îÐAø\u0010üÊ\u0018,ø\u0015\u0003Ü&õ\u0006\u0004\u0010þò\u0012\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0017\"\u0015õâ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ô\u0016÷ç \r\u0004ö\u0016ø\u0010òê ü\u0013ò\u0014\nÎ(\fö\u0001\u0014þ\u0006úÿ\u0011ö\u0016ø\u0010òê ü\u0013ò\u0014\nÚ\u0014\u0016÷à*ü\u000bû\f\t\u0002\u0001\u0012Ò/\u0001\u0006\u0002\u0002ú\f\tã(úøî\u000bë\u000b\u0006õ\u0006â,ø\u0015\u0003\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b&Ë:îô\nÜ@5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ8Ìî\nì\u000bI\u0004´Iþ\u000e\u0003ù\u0002\u0005\u000b\u000b°Oü\u0004\u0011¸\u0001\u0012Ü\u001b\u0002\bû\u0016ø\t\u0002ã\u001a\u0012\u0006û\u0006ü".getBytes("ISO-8859-1"), 0, bArr, 0, 1136);
            $$a = bArr;
            i2 = 52;
        } else {
            byte[] bArr2 = new byte[1136];
            System.arraycopy("BÉ|h\u0010ù\u0011\u0000ýþÍ<\u000eò\u0012û\u0004ý\u0013¾9\u0011ò\u0019í\u0004\rüÌ\u00191ò\u0019í\u0004\rüö\u0011ÿ\u0000\ròí$ô\u0005\t\u000e\b\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b&Ë3õô\n\u000b\u0003\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u0016%\u0014ø\u0010ö\u000e\bÞ\u0017\röÿ\u0006\u0015\u0000\u0003ö\f\tÐ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u00162\u0003Ú(\u0006ö\u0002\u000e\n\u0001\u0012Ø(þ\u000eøû\u000eØ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0001\u0012Õ&\u0006ü\u0011Ô(\f\u0001\u0012Ò/ø\u0004á!\u0005\b\u0000â(\f\u0001\u0012Ò!\u0005\b\u0000â(\f8\u0000\u0016ðÑ8\u0000\u0016ðÑú\u0018îÐ>\tÂ\u001b&\u0006üú\u0018îÐ>\tÂIü\u0006÷\b\fú\u0018îÐAø\u0010üÊ()ý\u0004ô\u000b\u0001\u0012ß%\u0000\u0004ø\u0010\u0005\b\u000fø\u0004ý\u0007\u0001\u0005\b\u0000\u0010ù\u0011\u0000ýþÍD\u0007¾\u00176÷\u0006ûÃ5ò\u0010\u0004ù\t\u0002ô\n\u0017í\b\t\u0001\u0010ì\u001eú\u000eôî\tí\u000bú\u0018îÐ>\tÂ\u001e\tù6î\u0005\u000e\u0007ø\t\u0002\u0015\u0000\u0003ö\f\tã\u0018\u0007ûë\u001f\u0006\u0003\u0000\rú\u0018îÐ>\tÂ\u001b&\u0006üí)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\f\u0006\u0007õî\u0006ð\u000b5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ7Í\u0001\u0012á\u0016\u0011ÿ\t\u0000ô\u0005ú\u0018îÐCú\u0012½*\u0000ý\u0001\u0012ß\u0014\u0016÷ú\u0018îÐ>\tÂ\u00176ô\u0003\u0002\u0010ö\u0002è(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u001e(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐ>\tÂ\u0019 \u0016ðë(\u0005\b\u0002â$\u0001öÿ\u000föÿ\u0006å2ú\u0003\u0010ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÓ(\u0005\b\u0002â$\u0001öÿ\u000f\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b(ÉHàô\n\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b&Ë3õô\n\u000b\u0003\u0001\u0012á\u0016\u0014ò\f\nóû\u0001\nöÿ\u0006õ\u0012á\u0016ÿ\u0006î\"\u0001\u0010î\u0007ï\u000bþú\u000eô\u0001\u0012Õ\u0001ú\u0018îÐ>\tÂ\u001b&\u0006üâ$\u0011ó\u0012ú\n\u0007þ\u0006\tøø\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0019$\u0016Ñ&\u0006ü\u0006õ\u0006ã$\u0016\u0001\u0012Ð$\u0014ÿ\u0000\f\u0002ôî\u0014\u0016÷\u0004\nü\u0012ô\u0001\u0012Ò,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nÜ(\u0005\b\u0002â$\u0001öÿ\u000f\u0001\u0012Ý\u001a\u0016ÿÔ,\t\u0001\nú\u0018îÐJ\u0002ø\u0006ÅOò\nÁ/\u0012\nØ,\t\u0001\n\u0001\u0012â\u0019\u0014îú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÙ)\u0002ÿ\b\u0002â$\u0001öÿ\u000fþÖ:þôß4\u0003ò\u001bú\u0018îÐ>\tÂ\u0018,\u0006\u0007õÿ\u0004\rü\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u001e(â\u001b\u000b\u0005\u0006\nÎ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ú\u0018îÐCþ\tÂ\u0017:þôà6ô\u0003\u0002\u0010ú\u0018îÐAø\u0010üÊ\u0018,ø\u0015\u0003Ü&õ\u0006\u0004\u0010þò\u0012\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0017\"\u0015õâ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010ô\u0016÷ç \r\u0004ö\u0016ø\u0010òê ü\u0013ò\u0014\nÎ(\fö\u0001\u0014þ\u0006úÿ\u0011ö\u0016ø\u0010òê ü\u0013ò\u0014\nÚ\u0014\u0016÷à*ü\u000bû\f\t\u0002\u0001\u0012Ò/\u0001\u0006\u0002\u0002ú\f\tã(úøî\u000bë\u000b\u0006õ\u0006â,ø\u0015\u0003\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b&Ë:îô\nÜ@5\u0015\u0003õ\u0012\u0002¿7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ8Ìî\nì\u000bI\u0004´Iþ\u000e\u0003ù\u0002\u0005\u000b\u000b°Oü\u0004\u0011¸\u0001\u0012Ü\u001b\u0002\bû\u0016ø\t\u0002ã\u001a\u0012\u0006û\u0006ü".getBytes("ISO-8859-1"), 0, bArr2, 0, 1136);
            $$a = bArr2;
            i2 = 90;
        }
        $$b = i2;
        int i6 = $10 + 39;
        $11 = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:664:0x1a34, code lost:
    
        r12 = r43;
        r15 = r51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:667:0x1a47, code lost:
    
        r2 = r46.getDeclaredConstructor(java.lang.Object.class, java.lang.Boolean.TYPE);
        r2.setAccessible(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:668:0x1a4e, code lost:
    
        if (r27 != false) goto L670;
     */
    /* JADX WARN: Code restructure failed: missing block: B:669:0x1a50, code lost:
    
        r3 = com.appsflyer.internal.AFi1hSDK.$11;
        r5 = (r3 ^ 41) + ((r3 & 41) << 1);
        com.appsflyer.internal.AFi1hSDK.$10 = r5 % 128;
        r3 = 2;
        r5 = r5 % 2;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:670:0x1a60, code lost:
    
        r3 = 2;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:671:0x1a62, code lost:
    
        r4 = java.lang.Boolean.valueOf(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:672:0x1a66, code lost:
    
        r5 = new java.lang.Object[r3];
        r5[0] = r1;
        r5[1] = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:673:0x1a6e, code lost:
    
        com.appsflyer.internal.AFi1hSDK.AFLogger = r2.newInstance(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:674:0x1a74, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:675:0x1a77, code lost:
    
        r2 = r38;
        r33 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:676:0x1a86, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:677:0x1a87, code lost:
    
        r1 = r0;
        r15 = r15;
        r39 = r39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:678:0x1a8c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:680:0x1a8e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1020:0x189a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x1a34 A[EDGE_INSN: B:1131:0x1a34->B:664:0x1a34 BREAK  A[LOOP:1: B:309:0x0bba->B:634:0x19da], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:832:0x1d24  */
    /* JADX WARN: Removed duplicated region for block: B:858:0x1da4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0554  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v102 */
    /* JADX WARN: Type inference failed for: r12v106 */
    /* JADX WARN: Type inference failed for: r12v107 */
    /* JADX WARN: Type inference failed for: r12v111 */
    /* JADX WARN: Type inference failed for: r12v112 */
    /* JADX WARN: Type inference failed for: r12v13, types: [int] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v56, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r12v62, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r12v71, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v72 */
    /* JADX WARN: Type inference failed for: r12v73 */
    /* JADX WARN: Type inference failed for: r12v74 */
    /* JADX WARN: Type inference failed for: r12v75 */
    /* JADX WARN: Type inference failed for: r12v91, types: [int] */
    /* JADX WARN: Type inference failed for: r12v94 */
    /* JADX WARN: Type inference failed for: r15v120 */
    /* JADX WARN: Type inference failed for: r15v123 */
    /* JADX WARN: Type inference failed for: r15v124 */
    /* JADX WARN: Type inference failed for: r15v139 */
    /* JADX WARN: Type inference failed for: r15v140 */
    /* JADX WARN: Type inference failed for: r15v148 */
    /* JADX WARN: Type inference failed for: r15v150 */
    /* JADX WARN: Type inference failed for: r15v151, types: [int] */
    /* JADX WARN: Type inference failed for: r15v156 */
    /* JADX WARN: Type inference failed for: r15v158 */
    /* JADX WARN: Type inference failed for: r15v191 */
    /* JADX WARN: Type inference failed for: r15v192 */
    /* JADX WARN: Type inference failed for: r15v193 */
    /* JADX WARN: Type inference failed for: r15v195 */
    /* JADX WARN: Type inference failed for: r15v196 */
    /* JADX WARN: Type inference failed for: r15v197 */
    /* JADX WARN: Type inference failed for: r15v198 */
    /* JADX WARN: Type inference failed for: r15v204 */
    /* JADX WARN: Type inference failed for: r15v205 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v71 */
    /* JADX WARN: Type inference failed for: r15v72 */
    /* JADX WARN: Type inference failed for: r15v76, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r15v78 */
    /* JADX WARN: Type inference failed for: r15v79 */
    /* JADX WARN: Type inference failed for: r15v80 */
    /* JADX WARN: Type inference failed for: r15v84 */
    /* JADX WARN: Type inference failed for: r15v87, types: [int] */
    /* JADX WARN: Type inference failed for: r15v91 */
    /* JADX WARN: Type inference failed for: r15v97 */
    /* JADX WARN: Type inference failed for: r1v95, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v173, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v201, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v212, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v112, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v124, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v168, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v175, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v266, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v298, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r4v184, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v189, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r5v171, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r7v132, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r7v82, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r8v176, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r8v195, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r8v205, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r8v206, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r9v139, types: [java.lang.reflect.Method] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    static {
        /*
            Method dump skipped, instructions count: 7720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1hSDK.<clinit>():void");
    }

    public static int getMediationNetwork(int i2) throws Throwable {
        int i3 = 2 % 2;
        int i4 = $10;
        int i5 = (i4 & 71) + (i4 | 71);
        int i6 = i5 % 128;
        $11 = i6;
        int i7 = i5 % 2;
        Object obj = AFLogger;
        int i8 = i6 + 105;
        $10 = i8 % 128;
        int i9 = i8 % 2;
        int i10 = (i6 ^ 73) + ((i6 & 73) << 1);
        $10 = i10 % 128;
        int i11 = i10 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i2)};
            byte[] bArr = $$a;
            int iIntValue = ((Integer) Class.forName($$c((short) 569, bArr[495], bArr[0]), true, (ClassLoader) unregisterClient).getMethod($$c((short) RtcEngineEvent.EvtType.EVT_JOIN_PUBLISHER, bArr[14], (byte) 70), Integer.TYPE).invoke(obj, objArr)).intValue();
            int i12 = $10 + 41;
            $11 = i12 % 128;
            int i13 = i12 % 2;
            return iIntValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int getRevenue(Object obj) throws Throwable {
        int i2 = 2 % 2;
        int i3 = $11;
        int i4 = (i3 ^ 3) + ((i3 & 3) << 1);
        $10 = i4 % 128;
        int i5 = i4 % 2;
        Object obj2 = AFLogger;
        int i6 = ((i3 | 121) << 1) - (i3 ^ 121);
        int i7 = i6 % 128;
        $10 = i7;
        int i8 = i6 % 2;
        int i9 = (i7 ^ 111) + ((i7 & 111) << 1);
        $11 = i9 % 128;
        int i10 = i9 % 2;
        try {
            byte[] bArr = $$a;
            int iIntValue = ((Integer) Class.forName($$c((short) 569, bArr[495], bArr[0]), true, (ClassLoader) unregisterClient).getMethod($$c((short) RtcEngineEvent.EvtType.EVT_JOIN_PUBLISHER, bArr[14], (byte) 70), Object.class).invoke(obj2, obj)).intValue();
            int i11 = $11;
            int i12 = (i11 ^ 35) + ((i11 & 35) << 1);
            $10 = i12 % 128;
            if (i12 % 2 == 0) {
                return iIntValue;
            }
            throw null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static Object getMonetizationNetwork(int i2, int i3, char c) throws Throwable {
        int i4 = 2 % 2;
        int i5 = $10;
        int i6 = (i5 & 41) + (i5 | 41);
        $11 = i6 % 128;
        Object obj = null;
        if (i6 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Object obj2 = AFLogger;
        int i7 = (i5 ^ 53) + ((i5 & 53) << 1);
        $11 = i7 % 128;
        int i8 = i7 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(c)};
            byte[] bArr = $$a;
            Class<?> cls = Class.forName($$c((short) 569, bArr[495], bArr[0]), true, (ClassLoader) unregisterClient);
            String str$$c = $$c((short) RtcEngineEvent.EvtType.EVT_JOIN_PUBLISHER, bArr[14], (byte) 70);
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getMethod(str$$c, cls2, cls2, Character.TYPE).invoke(obj2, objArr);
            int i9 = $10;
            int i10 = (i9 & 19) + (i9 | 19);
            $11 = i10 % 128;
            if (i10 % 2 != 0) {
                return objInvoke;
            }
            throw null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private AFi1hSDK() {
    }
}
