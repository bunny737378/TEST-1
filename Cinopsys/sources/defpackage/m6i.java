package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m6i extends ojg implements ut5 {
    public int A;
    public byte B;
    public boolean C;
    public Collection D;
    public List E;
    public Object F;
    public Object G;
    public final /* synthetic */ byte w = 0;
    public List x;
    public f7i y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6i(f7i f7iVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.G = f7iVar;
        this.C = z;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02b1 A[Catch: Exception -> 0x02fe, CancellationException -> 0x0314, TRY_LEAVE, TryCatch #0 {Exception -> 0x02fe, blocks: (B:7:0x002a, B:101:0x02ab, B:103:0x02b1, B:106:0x02bd, B:108:0x02c5, B:111:0x02e0, B:112:0x02e8, B:10:0x0042, B:100:0x02a0, B:13:0x0056, B:96:0x0282, B:16:0x0061, B:90:0x0257, B:19:0x0074, B:87:0x023a, B:91:0x025c, B:93:0x0266, B:22:0x0084, B:25:0x008f, B:28:0x009c), top: B:124:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x02ab A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x020c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4 A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fc A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x010e A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0134 A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:55:0x014d A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0154  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164  */
    /* JADX WARN: Code duplicated, block: B:60:0x0167  */
    /* JADX WARN: Code duplicated, block: B:64:0x018a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0197 A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, LOOP:3: B:66:0x0195->B:67:0x0197, LOOP_END, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01c5 A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, LOOP:4: B:69:0x01c3->B:70:0x01c5, LOOP_END, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:77:0x0212 A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x021c A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0223  */
    /* JADX WARN: Code duplicated, block: B:85:0x0230 A[Catch: Exception -> 0x02fb, CancellationException -> 0x0314, TRY_LEAVE, TryCatch #1 {Exception -> 0x02fb, blocks: (B:74:0x0201, B:75:0x020c, B:77:0x0212, B:79:0x021c, B:82:0x0226, B:83:0x022a, B:85:0x0230, B:36:0x00e2, B:38:0x00f0, B:31:0x00c6, B:34:0x00d4, B:40:0x00fc, B:42:0x010e, B:44:0x0126, B:46:0x012a, B:51:0x0134, B:53:0x013b, B:55:0x014d, B:57:0x0156, B:61:0x0169, B:62:0x017e, B:65:0x018b, B:67:0x0197, B:68:0x01b3, B:70:0x01c5, B:71:0x01db), top: B:125:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0255  */
    /* JADX WARN: Code duplicated, block: B:91:0x025c A[Catch: Exception -> 0x02fe, CancellationException -> 0x0314, TryCatch #0 {Exception -> 0x02fe, blocks: (B:7:0x002a, B:101:0x02ab, B:103:0x02b1, B:106:0x02bd, B:108:0x02c5, B:111:0x02e0, B:112:0x02e8, B:10:0x0042, B:100:0x02a0, B:13:0x0056, B:96:0x0282, B:16:0x0061, B:90:0x0257, B:19:0x0074, B:87:0x023a, B:91:0x025c, B:93:0x0266, B:22:0x0084, B:25:0x008f, B:28:0x009c), top: B:124:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0266 A[Catch: Exception -> 0x02fe, CancellationException -> 0x0314, TryCatch #0 {Exception -> 0x02fe, blocks: (B:7:0x002a, B:101:0x02ab, B:103:0x02b1, B:106:0x02bd, B:108:0x02c5, B:111:0x02e0, B:112:0x02e8, B:10:0x0042, B:100:0x02a0, B:13:0x0056, B:96:0x0282, B:16:0x0061, B:90:0x0257, B:19:0x0074, B:87:0x023a, B:91:0x025c, B:93:0x0266, B:22:0x0084, B:25:0x008f, B:28:0x009c), top: B:124:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x027e  */
    /* JADX WARN: Code duplicated, block: B:99:0x029e  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e0, code lost:
    
        if (r7.a(r6) != r13) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0297, code lost:
    
        if (r7.c(r9) != r13) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object z(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m6i.z(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((m6i) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new m6i(this.y, ja3Var);
            default:
                m6i m6iVar = new m6i((f7i) this.G, this.C, ja3Var);
                m6iVar.F = obj;
                return m6iVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[LOOP:0: B:87:0x02a3->B:115:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0299 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[LOOP:1: B:81:0x0271->B:119:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x01b3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, LOOP:6: B:37:0x00d2->B:38:0x00d4, LOOP_END, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x013e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0155 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, PHI: r1 r5 r6
      0x0155: PHI (r1v13 int) = (r1v11 int), (r1v14 int) binds: [B:43:0x0153, B:24:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0155: PHI (r5v10 java.util.List) = (r5v8 java.util.List), (r5v11 java.util.List) binds: [B:43:0x0153, B:24:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0155: PHI (r6v12 java.lang.Object) = (r6v11 java.lang.Object), (r6v16 java.lang.Object) binds: [B:43:0x0153, B:24:0x0083] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0166 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0193 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01ad A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01d4 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, PHI: r1 r5
      0x01d4: PHI (r1v15 int) = (r1v13 int), (r1v16 int) binds: [B:59:0x01d2, B:20:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r5v12 java.util.List) = (r5v10 java.util.List), (r5v13 java.util.List) binds: [B:59:0x01d2, B:20:0x0077] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01e9 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, LOOP:3: B:61:0x01e3->B:63:0x01e9, LOOP_END, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0218 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, PHI: r1 r3 r5 r6
      0x0218: PHI (r1v17 int) = (r1v15 int), (r1v18 int) binds: [B:65:0x0216, B:18:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0218: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v8 java.lang.Object) binds: [B:65:0x0216, B:18:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0218: PHI (r5v14 java.util.List) = (r5v12 java.util.List), (r5v15 java.util.List) binds: [B:65:0x0216, B:18:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0218: PHI (r6v19 java.util.Set) = (r6v18 java.util.Set), (r6v20 java.util.Set) binds: [B:65:0x0216, B:18:0x006e] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0277 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:89:0x02a9 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:93:0x02db A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02df A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f2 A[Catch: Exception -> 0x02f8, CancellationException -> 0x0310, TryCatch #2 {CancellationException -> 0x0310, Exception -> 0x02f8, blocks: (B:8:0x0035, B:87:0x02a3, B:89:0x02a9, B:92:0x02cc, B:11:0x0048, B:81:0x0271, B:83:0x0277, B:14:0x0059, B:68:0x0234, B:69:0x023f, B:71:0x0245, B:73:0x0252, B:75:0x0258, B:76:0x025c, B:78:0x0262, B:80:0x0268, B:86:0x029a, B:17:0x006b, B:66:0x0218, B:20:0x0077, B:60:0x01d4, B:61:0x01e3, B:63:0x01e9, B:64:0x01fd, B:23:0x0080, B:44:0x0155, B:45:0x0160, B:47:0x0166, B:49:0x017d, B:50:0x0181, B:52:0x0193, B:54:0x01ad, B:57:0x01b3, B:58:0x01c4, B:26:0x008b, B:42:0x0143, B:29:0x0092, B:34:0x00ba, B:36:0x00c0, B:38:0x00d4, B:39:0x012c, B:93:0x02db, B:95:0x02df, B:98:0x02ee, B:99:0x02f2, B:100:0x02f7, B:32:0x009b), top: B:111:0x001d }] */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0232, code lost:
    
        if (r4 != r11) goto L68;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r40) {
        /*
            Method dump skipped, instruction units count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m6i.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6i(f7i f7iVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = f7iVar;
    }
}
