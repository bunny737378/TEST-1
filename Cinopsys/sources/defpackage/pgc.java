package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class pgc {
    public static final ef8 c = new ef8("ProviderCatalog");
    public final zmh a;
    public final mgc b;

    public pgc(zmh zmhVar, mgc mgcVar) {
        zmhVar.getClass();
        mgcVar.getClass();
        this.a = zmhVar;
        this.b = mgcVar;
    }

    public static void a(pw7 pw7Var, bfh bfhVar, String str, String str2, long j) {
        int iIntValue;
        Integer num;
        Integer num2 = bfhVar.a;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            String str3 = bfhVar.b;
            if (str3 != null) {
                String str4 = bfhVar.c;
                Map map = bfhVar.e;
                if (map == null || (num = (Integer) map.get(str2)) == null) {
                    Integer num3 = bfhVar.d;
                    iIntValue = num3 != null ? num3.intValue() : 0;
                } else {
                    iIntValue = num.intValue();
                }
                pw7Var.add(new ngc(0L, str2, str, iIntValue2, str3, str4, iIntValue, j));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2 A[Catch: IOException -> 0x014f, TryCatch #0 {IOException -> 0x014f, blocks: (B:15:0x003a, B:20:0x0049, B:39:0x00d0, B:41:0x00e2, B:43:0x00e6, B:44:0x00ea, B:46:0x00f0, B:47:0x00fe, B:49:0x0104, B:51:0x0108, B:52:0x010c, B:54:0x0112, B:55:0x0124, B:57:0x0130, B:59:0x0133, B:61:0x0148, B:23:0x0053, B:36:0x00aa, B:34:0x008c), top: B:69:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0 A[Catch: IOException -> 0x014f, LOOP:0: B:44:0x00ea->B:46:0x00f0, LOOP_END, TryCatch #0 {IOException -> 0x014f, blocks: (B:15:0x003a, B:20:0x0049, B:39:0x00d0, B:41:0x00e2, B:43:0x00e6, B:44:0x00ea, B:46:0x00f0, B:47:0x00fe, B:49:0x0104, B:51:0x0108, B:52:0x010c, B:54:0x0112, B:55:0x0124, B:57:0x0130, B:59:0x0133, B:61:0x0148, B:23:0x0053, B:36:0x00aa, B:34:0x008c), top: B:69:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0104 A[Catch: IOException -> 0x014f, TryCatch #0 {IOException -> 0x014f, blocks: (B:15:0x003a, B:20:0x0049, B:39:0x00d0, B:41:0x00e2, B:43:0x00e6, B:44:0x00ea, B:46:0x00f0, B:47:0x00fe, B:49:0x0104, B:51:0x0108, B:52:0x010c, B:54:0x0112, B:55:0x0124, B:57:0x0130, B:59:0x0133, B:61:0x0148, B:23:0x0053, B:36:0x00aa, B:34:0x008c), top: B:69:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0112 A[Catch: IOException -> 0x014f, LOOP:1: B:52:0x010c->B:54:0x0112, LOOP_END, TryCatch #0 {IOException -> 0x014f, blocks: (B:15:0x003a, B:20:0x0049, B:39:0x00d0, B:41:0x00e2, B:43:0x00e6, B:44:0x00ea, B:46:0x00f0, B:47:0x00fe, B:49:0x0104, B:51:0x0108, B:52:0x010c, B:54:0x0112, B:55:0x0124, B:57:0x0130, B:59:0x0133, B:61:0x0148, B:23:0x0053, B:36:0x00aa, B:34:0x008c), top: B:69:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0130 A[Catch: IOException -> 0x014f, TryCatch #0 {IOException -> 0x014f, blocks: (B:15:0x003a, B:20:0x0049, B:39:0x00d0, B:41:0x00e2, B:43:0x00e6, B:44:0x00ea, B:46:0x00f0, B:47:0x00fe, B:49:0x0104, B:51:0x0108, B:52:0x010c, B:54:0x0112, B:55:0x0124, B:57:0x0130, B:59:0x0133, B:61:0x0148, B:23:0x0053, B:36:0x00aa, B:34:0x008c), top: B:69:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0133 A[Catch: IOException -> 0x014f, TryCatch #0 {IOException -> 0x014f, blocks: (B:15:0x003a, B:20:0x0049, B:39:0x00d0, B:41:0x00e2, B:43:0x00e6, B:44:0x00ea, B:46:0x00f0, B:47:0x00fe, B:49:0x0104, B:51:0x0108, B:52:0x010c, B:54:0x0112, B:55:0x0124, B:57:0x0130, B:59:0x0133, B:61:0x0148, B:23:0x0053, B:36:0x00aa, B:34:0x008c), top: B:69:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0148 A[Catch: IOException -> 0x014f, TRY_LEAVE, TryCatch #0 {IOException -> 0x014f, blocks: (B:15:0x003a, B:20:0x0049, B:39:0x00d0, B:41:0x00e2, B:43:0x00e6, B:44:0x00ea, B:46:0x00f0, B:47:0x00fe, B:49:0x0104, B:51:0x0108, B:52:0x010c, B:54:0x0112, B:55:0x0124, B:57:0x0130, B:59:0x0133, B:61:0x0148, B:23:0x0053, B:36:0x00aa, B:34:0x008c), top: B:69:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014a, code lost:
    
        if (r0 == r10) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ja3, pbd] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pgc.b(java.lang.String, la3):java.lang.Object");
    }
}
