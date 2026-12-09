package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class uid implements e16 {
    public f56 A;
    public vz5 B;
    public p06 C;
    public o06 D;
    public jz5 E;
    public zy5 F;
    public boolean G;
    public k16 H;
    public boolean I;
    public boolean J;
    public i16 K;
    public l16 L;
    public final h16 a;
    public vv c;
    public z06 d;
    public x3a e;
    public pe8 f;
    public boolean g;
    public RenderEffect h;
    public oy5 i;
    public x3a j;
    public ly5 k;
    public xfl l;
    public RenderEffect m;
    public j56 u;
    public a57 v;
    public j56 w;
    public z06 x;
    public boolean y;
    public final bg2 b = new bg2((byte) 18);
    public final v70 n = new v70(new x06(this, new n9a((byte) 24)));
    public final v70 o = new v70(new x06(this, new n9a((byte) 25)));
    public final v70 p = new v70(new x06(this, new n9a((byte) 26)));
    public final v70 q = new v70(new x06(this, new n9a(this)));
    public final ehd r = new ehd();
    public final ehd s = new ehd();
    public final ehd t = new ehd();
    public final gy0 z = new gy0((byte) 10);

    public uid(h16 h16Var) {
        this.a = h16Var;
    }

    public static void y(uid uidVar, f56 f56Var, boolean z, int i) {
        if ((i & 1) != 0) {
            f56Var = uidVar.A;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        gy0 gy0Var = uidVar.z;
        pq6 pq6Var = (pq6) gy0Var.v;
        f56[] f56VarArr = (f56[]) gy0Var.u;
        j56[] j56VarArr = (j56[]) gy0Var.t;
        pq6Var.I(f56Var);
        for (v06 v06Var : kz5.a) {
            j56 j56Var = j56VarArr[v06Var.ordinal()];
            f56 f56Var2 = f56VarArr[v06Var.ordinal()];
            if (f56Var2 == null) {
                f56Var2 = f56Var;
            }
            if (j56Var != null && !j56Var.s && f56Var2 != null) {
                f56Var2.a(j56Var);
            }
        }
        ze0.H0(0, j56VarArr.length, null, j56VarArr);
        ze0.H0(0, f56VarArr.length, null, f56VarArr);
        gy0Var.w = null;
        uidVar.A = null;
        uidVar.d = null;
        uidVar.h = null;
        uidVar.i = null;
        uidVar.m = null;
        if (z) {
            uidVar.c = null;
            uidVar.e = null;
            uidVar.f = null;
            uidVar.g = false;
            uidVar.j = null;
            uidVar.k = null;
            uidVar.l = null;
            uidVar.n.t = null;
            uidVar.o.t = null;
            uidVar.p.t = null;
            uidVar.q.t = null;
        }
        uidVar.m();
        uidVar.B = null;
        uidVar.C = null;
        uidVar.D = null;
        uidVar.E = null;
        uidVar.F = null;
        uidVar.H = null;
        uidVar.G = false;
        uidVar.p();
        uidVar.o();
    }

    @Override // defpackage.e16
    public final void a() {
        y(this, null, true, 1);
    }

    @Override // defpackage.e16
    public final void b() {
        y(this, null, false, 1);
    }

    @Override // defpackage.e16
    public final void c() {
        y(this, null, false, 1);
    }

    @Override // defpackage.e16
    public final void d() {
        o();
        p();
        m();
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.H = null;
        this.G = false;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0179 A[Catch: all -> 0x028a, TRY_LEAVE, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x018d A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0192 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0196 A[Catch: all -> 0x028a, TRY_LEAVE, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01ae A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01b6 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c2 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x01c7 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x01cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:140:0x0202 A[Catch: all -> 0x028a, TRY_LEAVE, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x021a A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0224 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0228  */
    /* JADX WARN: Code duplicated, block: B:153:0x022b A[ADDED_TO_REGION, Catch: all -> 0x028a, REMOVE, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x022f A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0275 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bd A[Catch: all -> 0x028a, TRY_ENTER, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8 A[Catch: all -> 0x028a, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x010e A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0116 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x011a  */
    /* JADX WARN: Code duplicated, block: B:77:0x011d A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0121  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0129 A[Catch: all -> 0x028a, TRY_LEAVE, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x012f A[Catch: all -> 0x028a, TRY_ENTER, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0140 A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0149  */
    /* JADX WARN: Code duplicated, block: B:94:0x015a A[Catch: all -> 0x028a, TryCatch #7 {all -> 0x028a, blocks: (B:19:0x0047, B:24:0x005e, B:26:0x0066, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:34:0x0088, B:36:0x0090, B:41:0x00af, B:44:0x00bd, B:46:0x00c1, B:52:0x00d7, B:50:0x00cf, B:55:0x00e0, B:57:0x00e8, B:59:0x00ec, B:65:0x00f8, B:67:0x0105, B:81:0x0124, B:82:0x0129, B:85:0x012f, B:87:0x0140, B:91:0x014b, B:92:0x0154, B:94:0x015a, B:99:0x0166, B:101:0x016a, B:103:0x0173, B:110:0x018d, B:111:0x0192, B:113:0x0196, B:116:0x01a5, B:126:0x01c2, B:127:0x01c7, B:130:0x01cf, B:132:0x01ee, B:134:0x01f3, B:136:0x01f8, B:137:0x01fb, B:140:0x0202, B:143:0x0211, B:164:0x0275, B:165:0x0277, B:145:0x0216, B:146:0x0219, B:147:0x021a, B:149:0x0224, B:153:0x022b, B:154:0x022f, B:156:0x0233, B:159:0x023a, B:162:0x0270, B:167:0x0281, B:168:0x0284, B:118:0x01aa, B:119:0x01ad, B:120:0x01ae, B:122:0x01b6, B:106:0x0179, B:108:0x0188, B:170:0x0286, B:171:0x0289, B:69:0x010a, B:70:0x010d, B:71:0x010e, B:73:0x0116, B:77:0x011d, B:40:0x009c, B:161:0x0247, B:107:0x0182, B:142:0x020e, B:131:0x01d8, B:115:0x01a1, B:66:0x0101), top: B:193:0x0047, outer: #1, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0160  */
    /* JADX WARN: Code duplicated, block: B:98:0x0164 A[ADDED_TO_REGION] */
    @Override // defpackage.e16
    public final void f(p86 p86Var, p86 p86Var2) {
        jz5 jz5Var;
        ysf ysfVar;
        vz5 vz5Var;
        l16 l16Var;
        boolean z;
        i16 i16Var;
        boolean z2;
        gy0 gy0Var;
        j56 j56VarV;
        k16 k16Var;
        v06 v06Var;
        m16 m16VarG;
        j56 j56VarS;
        vz5 vz5Var2;
        woi woiVarU;
        j56 j56Var;
        a57 a57Var;
        boolean z3;
        i16 i16Var2;
        wl2 wl2Var;
        boolean zA;
        Trace.beginSection(d26.Q("HazeGlass.runtimeDraw"));
        try {
            vz5 vz5Var3 = this.B;
            if (vz5Var3 != null) {
                float f = vz5Var3.f;
                p06 p06Var = this.C;
                if (p06Var != null) {
                    long j = p06Var.h;
                    jy5 jy5Var = p06Var.a;
                    o06 o06Var = this.D;
                    if (o06Var != null && (jz5Var = this.E) != null) {
                        zy5 zy5Var = this.F;
                        if (f <= 0.0f) {
                            this.I = false;
                        } else {
                            long j2 = jy5Var.c;
                            boolean z4 = false;
                            if (s06.Z(j2)) {
                                ysfVar = new ysf(j2);
                            } else {
                                c();
                                ysfVar = null;
                            }
                            if (ysfVar != null) {
                                try {
                                    l16 l16Var2 = this.L;
                                    hy5 hy5Var = vz5Var3.h;
                                    float f2 = p06Var.f;
                                    sz5 sz5Var = vz5Var3.i;
                                    jz5 jz5Var2 = vz5Var3.c.a ? jz5Var : null;
                                    i06 i06Var = vz5Var3.j;
                                    z06 z06Var = vz5Var3.k;
                                    if (l16Var2 != null) {
                                        vz5Var = vz5Var3;
                                        if (e77.i(l16Var2.a, hy5Var) && Float.compare(l16Var2.b, f2) == 0 && l16Var2.c.equals(sz5Var) && e77.i(l16Var2.f, jz5Var2) && e77.i(l16Var2.d, i06Var) && e77.i(l16Var2.e, z06Var)) {
                                            l16Var = l16Var2;
                                        }
                                        j16 j16VarZ = ual.Z(p86Var2, jy5Var.d, j, this.K);
                                        z = j16VarZ.a;
                                        i16Var = j16VarZ.b;
                                        if (z) {
                                            if (z || (i16Var != null && i16Var.equals(this.K) && this.G && this.I)) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                            gy0Var = this.z;
                                            if (z2) {
                                                Trace.beginSection(d26.Q("HazeGlass.source"));
                                                try {
                                                    j56VarV = v(p86Var, p86Var2, p06Var);
                                                    Trace.endSection();
                                                } catch (Throwable th) {
                                                    Trace.endSection();
                                                    throw th;
                                                }
                                            } else {
                                                j56VarV = ((j56[]) gy0Var.t)[0];
                                                if (j56VarV == null) {
                                                    j56VarV = null;
                                                } else {
                                                    if (j56VarV.s) {
                                                        j56VarV = null;
                                                    }
                                                    if (j56VarV != null || !this.I) {
                                                        j56VarV = null;
                                                    }
                                                }
                                            }
                                            if (j56VarV == null) {
                                                c();
                                            } else {
                                                k16Var = this.H;
                                                v06Var = v06.A;
                                                if (k16Var == null) {
                                                    gy0Var.getClass();
                                                    boolean zY = gy0Var.y(v06.w);
                                                    if (o06Var.b != null || gy0Var.y(v06Var)) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    k16Var = new k16(true, true, zY, true, z3);
                                                }
                                                m16VarG = ual.g(l16Var2, l16Var, z2, k16Var);
                                                if (l16Var2 != null || !l16Var2.a(l16Var)) {
                                                    z4 = true;
                                                }
                                                if (z2 && !z4 && this.I) {
                                                    j56VarS = ((j56[]) gy0Var.t)[4];
                                                    if (j56VarS == null || j56VarS.s) {
                                                        j56VarS = null;
                                                    }
                                                } else {
                                                    Trace.beginSection(d26.Q("HazeGlass.optical"));
                                                    try {
                                                        j56VarS = s(p86Var, j56VarV, p06Var, o06Var.a);
                                                        Trace.endSection();
                                                    } catch (Throwable th2) {
                                                        Trace.endSection();
                                                        throw th2;
                                                    }
                                                }
                                                if (j56VarS == null) {
                                                    c();
                                                } else {
                                                    if (m16VarG.e) {
                                                        Trace.beginSection(d26.Q("HazeGlass.rim"));
                                                        vz5Var2 = vz5Var;
                                                        try {
                                                            woiVarU = u(p86Var, vz5Var2, o06Var);
                                                            Trace.endSection();
                                                        } catch (Throwable th3) {
                                                            Trace.endSection();
                                                            throw th3;
                                                        }
                                                    } else {
                                                        vz5Var2 = vz5Var;
                                                        woiVarU = woi.a;
                                                        if (o06Var.b != null) {
                                                            gy0Var.getClass();
                                                            if (!gy0Var.y(v06Var)) {
                                                                woiVarU = null;
                                                            }
                                                        }
                                                    }
                                                    if (woiVarU == null) {
                                                        c();
                                                    } else if (jz5Var.a() || zy5Var == null) {
                                                        if (f >= 1.0f) {
                                                            Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                            try {
                                                                q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                Trace.endSection();
                                                            } finally {
                                                                Trace.endSection();
                                                            }
                                                        } else {
                                                            j56Var = (j56) ((pq6) gy0Var.v).t;
                                                            if (j56Var != null || j56Var.s) {
                                                                j56Var = null;
                                                            }
                                                            if (j56Var == null && (a57Var = vz5Var2.g) != null) {
                                                                long j3 = a57Var.a;
                                                                Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                try {
                                                                    j56Var.g(f);
                                                                    j56Var.h(3);
                                                                    j56Var.j(1);
                                                                    j56Var.l(null);
                                                                    p86Var.q.A(j3, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                    j56Var.m(0L, d26.P(j3), 0.0f);
                                                                    qt.t(p86Var, j56Var);
                                                                    Trace.endSection();
                                                                } finally {
                                                                    Trace.endSection();
                                                                }
                                                            } else {
                                                                c();
                                                            }
                                                        }
                                                        if (z2) {
                                                            this.K = i16Var;
                                                        }
                                                        this.L = l16Var;
                                                        this.I = true;
                                                        w(o06Var);
                                                    } else {
                                                        Trace.beginSection(d26.Q("HazeGlass.interactionLighting"));
                                                        try {
                                                            j56 j56VarT = t(p86Var, ual.Y((yy5) this.q.u, zy5Var.c, p06Var.j, p06Var.x), zy5Var);
                                                            Trace.endSection();
                                                            if (j56VarT == null) {
                                                                c();
                                                            } else {
                                                                if (f >= 1.0f) {
                                                                    Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                                    q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                    Trace.endSection();
                                                                } else {
                                                                    j56Var = (j56) ((pq6) gy0Var.v).t;
                                                                    if (j56Var != null) {
                                                                        j56Var = null;
                                                                    } else {
                                                                        j56Var = null;
                                                                    }
                                                                    if (j56Var == null) {
                                                                        c();
                                                                    } else {
                                                                        long j4 = a57Var.a;
                                                                        Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                        j56Var.g(f);
                                                                        j56Var.h(3);
                                                                        j56Var.j(1);
                                                                        j56Var.l(null);
                                                                        p86Var.q.A(j4, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                        j56Var.m(0L, d26.P(j4), 0.0f);
                                                                        qt.t(p86Var, j56Var);
                                                                        Trace.endSection();
                                                                    }
                                                                }
                                                                if (z2) {
                                                                    this.K = i16Var;
                                                                }
                                                                this.L = l16Var;
                                                                this.I = true;
                                                                w(o06Var);
                                                            }
                                                        } catch (Throwable th4) {
                                                            Trace.endSection();
                                                            throw th4;
                                                        }
                                                    }
                                                }
                                            }
                                            c();
                                        } else {
                                            i16Var2 = this.K;
                                            if (i16Var2 != null) {
                                                wl2Var = new wl2(i16Var2.e);
                                            } else {
                                                wl2Var = null;
                                            }
                                            if (wl2Var == null) {
                                                zA = false;
                                            } else {
                                                zA = ili.a(wl2Var.a, j);
                                            }
                                            if (zA) {
                                                if (z) {
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                }
                                                gy0Var = this.z;
                                                if (z2) {
                                                    Trace.beginSection(d26.Q("HazeGlass.source"));
                                                    j56VarV = v(p86Var, p86Var2, p06Var);
                                                    Trace.endSection();
                                                } else {
                                                    j56VarV = ((j56[]) gy0Var.t)[0];
                                                    if (j56VarV == null) {
                                                        j56VarV = null;
                                                    } else {
                                                        if (j56VarV.s) {
                                                            j56VarV = null;
                                                        }
                                                        if (j56VarV != null) {
                                                            j56VarV = null;
                                                        } else {
                                                            j56VarV = null;
                                                        }
                                                    }
                                                }
                                                if (j56VarV == null) {
                                                    c();
                                                } else {
                                                    k16Var = this.H;
                                                    v06Var = v06.A;
                                                    if (k16Var == null) {
                                                        gy0Var.getClass();
                                                        boolean zY2 = gy0Var.y(v06.w);
                                                        if (o06Var.b != null) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = true;
                                                        }
                                                        k16Var = new k16(true, true, zY2, true, z3);
                                                    }
                                                    m16VarG = ual.g(l16Var2, l16Var, z2, k16Var);
                                                    if (l16Var2 != null) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = true;
                                                    }
                                                    if (z2) {
                                                        Trace.beginSection(d26.Q("HazeGlass.optical"));
                                                        j56VarS = s(p86Var, j56VarV, p06Var, o06Var.a);
                                                        Trace.endSection();
                                                        if (j56VarS == null) {
                                                            c();
                                                        } else {
                                                            if (m16VarG.e) {
                                                                Trace.beginSection(d26.Q("HazeGlass.rim"));
                                                                vz5Var2 = vz5Var;
                                                                woiVarU = u(p86Var, vz5Var2, o06Var);
                                                                Trace.endSection();
                                                            } else {
                                                                vz5Var2 = vz5Var;
                                                                woiVarU = woi.a;
                                                                if (o06Var.b != null) {
                                                                    gy0Var.getClass();
                                                                    if (!gy0Var.y(v06Var)) {
                                                                        woiVarU = null;
                                                                    }
                                                                }
                                                            }
                                                            if (woiVarU == null) {
                                                                c();
                                                            } else if (jz5Var.a()) {
                                                                if (f >= 1.0f) {
                                                                    Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                                    q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                    Trace.endSection();
                                                                } else {
                                                                    j56Var = (j56) ((pq6) gy0Var.v).t;
                                                                    if (j56Var != null) {
                                                                        j56Var = null;
                                                                    } else {
                                                                        j56Var = null;
                                                                    }
                                                                    if (j56Var == null) {
                                                                        c();
                                                                    } else {
                                                                        long j5 = a57Var.a;
                                                                        Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                        j56Var.g(f);
                                                                        j56Var.h(3);
                                                                        j56Var.j(1);
                                                                        j56Var.l(null);
                                                                        p86Var.q.A(j5, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                        j56Var.m(0L, d26.P(j5), 0.0f);
                                                                        qt.t(p86Var, j56Var);
                                                                        Trace.endSection();
                                                                    }
                                                                }
                                                                if (z2) {
                                                                    this.K = i16Var;
                                                                }
                                                                this.L = l16Var;
                                                                this.I = true;
                                                                w(o06Var);
                                                            } else {
                                                                if (f >= 1.0f) {
                                                                    Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                                    q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                    Trace.endSection();
                                                                } else {
                                                                    j56Var = (j56) ((pq6) gy0Var.v).t;
                                                                    if (j56Var != null) {
                                                                        j56Var = null;
                                                                    } else {
                                                                        j56Var = null;
                                                                    }
                                                                    if (j56Var == null) {
                                                                        c();
                                                                    } else {
                                                                        long j6 = a57Var.a;
                                                                        Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                        j56Var.g(f);
                                                                        j56Var.h(3);
                                                                        j56Var.j(1);
                                                                        j56Var.l(null);
                                                                        p86Var.q.A(j6, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                        j56Var.m(0L, d26.P(j6), 0.0f);
                                                                        qt.t(p86Var, j56Var);
                                                                        Trace.endSection();
                                                                    }
                                                                }
                                                                if (z2) {
                                                                    this.K = i16Var;
                                                                }
                                                                this.L = l16Var;
                                                                this.I = true;
                                                                w(o06Var);
                                                            }
                                                        }
                                                    } else {
                                                        Trace.beginSection(d26.Q("HazeGlass.optical"));
                                                        j56VarS = s(p86Var, j56VarV, p06Var, o06Var.a);
                                                        Trace.endSection();
                                                        if (j56VarS == null) {
                                                            c();
                                                        } else {
                                                            if (m16VarG.e) {
                                                                Trace.beginSection(d26.Q("HazeGlass.rim"));
                                                                vz5Var2 = vz5Var;
                                                                woiVarU = u(p86Var, vz5Var2, o06Var);
                                                                Trace.endSection();
                                                            } else {
                                                                vz5Var2 = vz5Var;
                                                                woiVarU = woi.a;
                                                                if (o06Var.b != null) {
                                                                    gy0Var.getClass();
                                                                    if (!gy0Var.y(v06Var)) {
                                                                        woiVarU = null;
                                                                    }
                                                                }
                                                            }
                                                            if (woiVarU == null) {
                                                                c();
                                                            } else if (jz5Var.a()) {
                                                                if (f >= 1.0f) {
                                                                    Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                                    q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                    Trace.endSection();
                                                                } else {
                                                                    j56Var = (j56) ((pq6) gy0Var.v).t;
                                                                    if (j56Var != null) {
                                                                        j56Var = null;
                                                                    } else {
                                                                        j56Var = null;
                                                                    }
                                                                    if (j56Var == null) {
                                                                        c();
                                                                    } else {
                                                                        long j7 = a57Var.a;
                                                                        Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                        j56Var.g(f);
                                                                        j56Var.h(3);
                                                                        j56Var.j(1);
                                                                        j56Var.l(null);
                                                                        p86Var.q.A(j7, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                        j56Var.m(0L, d26.P(j7), 0.0f);
                                                                        qt.t(p86Var, j56Var);
                                                                        Trace.endSection();
                                                                    }
                                                                }
                                                                if (z2) {
                                                                    this.K = i16Var;
                                                                }
                                                                this.L = l16Var;
                                                                this.I = true;
                                                                w(o06Var);
                                                            } else {
                                                                if (f >= 1.0f) {
                                                                    Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                                    q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                    Trace.endSection();
                                                                } else {
                                                                    j56Var = (j56) ((pq6) gy0Var.v).t;
                                                                    if (j56Var != null) {
                                                                        j56Var = null;
                                                                    } else {
                                                                        j56Var = null;
                                                                    }
                                                                    if (j56Var == null) {
                                                                        c();
                                                                    } else {
                                                                        long j8 = a57Var.a;
                                                                        Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                        j56Var.g(f);
                                                                        j56Var.h(3);
                                                                        j56Var.j(1);
                                                                        j56Var.l(null);
                                                                        p86Var.q.A(j8, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                        j56Var.m(0L, d26.P(j8), 0.0f);
                                                                        qt.t(p86Var, j56Var);
                                                                        Trace.endSection();
                                                                    }
                                                                }
                                                                if (z2) {
                                                                    this.K = i16Var;
                                                                }
                                                                this.L = l16Var;
                                                                this.I = true;
                                                                w(o06Var);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                c();
                                            }
                                            c();
                                        }
                                    } else {
                                        vz5Var = vz5Var3;
                                    }
                                    l16Var = new l16(hy5Var, f2, sz5Var, i06Var, z06Var, jz5Var2);
                                    j16 j16VarZ2 = ual.Z(p86Var2, jy5Var.d, j, this.K);
                                    z = j16VarZ2.a;
                                    i16Var = j16VarZ2.b;
                                    if (z) {
                                        if (z) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        gy0Var = this.z;
                                        if (z2) {
                                            Trace.beginSection(d26.Q("HazeGlass.source"));
                                            j56VarV = v(p86Var, p86Var2, p06Var);
                                            Trace.endSection();
                                        } else {
                                            j56VarV = ((j56[]) gy0Var.t)[0];
                                            if (j56VarV == null) {
                                                j56VarV = null;
                                            } else {
                                                if (j56VarV.s) {
                                                    j56VarV = null;
                                                }
                                                if (j56VarV != null) {
                                                    j56VarV = null;
                                                } else {
                                                    j56VarV = null;
                                                }
                                            }
                                        }
                                        if (j56VarV == null) {
                                            c();
                                        } else {
                                            k16Var = this.H;
                                            v06Var = v06.A;
                                            if (k16Var == null) {
                                                gy0Var.getClass();
                                                boolean zY3 = gy0Var.y(v06.w);
                                                if (o06Var.b != null) {
                                                    z3 = true;
                                                } else {
                                                    z3 = true;
                                                }
                                                k16Var = new k16(true, true, zY3, true, z3);
                                            }
                                            m16VarG = ual.g(l16Var2, l16Var, z2, k16Var);
                                            if (l16Var2 != null) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                            }
                                            if (z2) {
                                                Trace.beginSection(d26.Q("HazeGlass.optical"));
                                                j56VarS = s(p86Var, j56VarV, p06Var, o06Var.a);
                                                Trace.endSection();
                                                if (j56VarS == null) {
                                                    c();
                                                } else {
                                                    if (m16VarG.e) {
                                                        Trace.beginSection(d26.Q("HazeGlass.rim"));
                                                        vz5Var2 = vz5Var;
                                                        woiVarU = u(p86Var, vz5Var2, o06Var);
                                                        Trace.endSection();
                                                    } else {
                                                        vz5Var2 = vz5Var;
                                                        woiVarU = woi.a;
                                                        if (o06Var.b != null) {
                                                            gy0Var.getClass();
                                                            if (!gy0Var.y(v06Var)) {
                                                                woiVarU = null;
                                                            }
                                                        }
                                                    }
                                                    if (woiVarU == null) {
                                                        c();
                                                    } else if (jz5Var.a()) {
                                                        if (f >= 1.0f) {
                                                            Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                            q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                            Trace.endSection();
                                                        } else {
                                                            j56Var = (j56) ((pq6) gy0Var.v).t;
                                                            if (j56Var != null) {
                                                                j56Var = null;
                                                            } else {
                                                                j56Var = null;
                                                            }
                                                            if (j56Var == null) {
                                                                c();
                                                            } else {
                                                                long j9 = a57Var.a;
                                                                Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                j56Var.g(f);
                                                                j56Var.h(3);
                                                                j56Var.j(1);
                                                                j56Var.l(null);
                                                                p86Var.q.A(j9, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                j56Var.m(0L, d26.P(j9), 0.0f);
                                                                qt.t(p86Var, j56Var);
                                                                Trace.endSection();
                                                            }
                                                        }
                                                        if (z2) {
                                                            this.K = i16Var;
                                                        }
                                                        this.L = l16Var;
                                                        this.I = true;
                                                        w(o06Var);
                                                    } else {
                                                        if (f >= 1.0f) {
                                                            Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                            q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                            Trace.endSection();
                                                        } else {
                                                            j56Var = (j56) ((pq6) gy0Var.v).t;
                                                            if (j56Var != null) {
                                                                j56Var = null;
                                                            } else {
                                                                j56Var = null;
                                                            }
                                                            if (j56Var == null) {
                                                                c();
                                                            } else {
                                                                long j10 = a57Var.a;
                                                                Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                j56Var.g(f);
                                                                j56Var.h(3);
                                                                j56Var.j(1);
                                                                j56Var.l(null);
                                                                p86Var.q.A(j10, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                j56Var.m(0L, d26.P(j10), 0.0f);
                                                                qt.t(p86Var, j56Var);
                                                                Trace.endSection();
                                                            }
                                                        }
                                                        if (z2) {
                                                            this.K = i16Var;
                                                        }
                                                        this.L = l16Var;
                                                        this.I = true;
                                                        w(o06Var);
                                                    }
                                                }
                                            } else {
                                                Trace.beginSection(d26.Q("HazeGlass.optical"));
                                                j56VarS = s(p86Var, j56VarV, p06Var, o06Var.a);
                                                Trace.endSection();
                                                if (j56VarS == null) {
                                                    c();
                                                } else {
                                                    if (m16VarG.e) {
                                                        Trace.beginSection(d26.Q("HazeGlass.rim"));
                                                        vz5Var2 = vz5Var;
                                                        woiVarU = u(p86Var, vz5Var2, o06Var);
                                                        Trace.endSection();
                                                    } else {
                                                        vz5Var2 = vz5Var;
                                                        woiVarU = woi.a;
                                                        if (o06Var.b != null) {
                                                            gy0Var.getClass();
                                                            if (!gy0Var.y(v06Var)) {
                                                                woiVarU = null;
                                                            }
                                                        }
                                                    }
                                                    if (woiVarU == null) {
                                                        c();
                                                    } else if (jz5Var.a()) {
                                                        if (f >= 1.0f) {
                                                            Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                            q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                            Trace.endSection();
                                                        } else {
                                                            j56Var = (j56) ((pq6) gy0Var.v).t;
                                                            if (j56Var != null) {
                                                                j56Var = null;
                                                            } else {
                                                                j56Var = null;
                                                            }
                                                            if (j56Var == null) {
                                                                c();
                                                            } else {
                                                                long j11 = a57Var.a;
                                                                Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                j56Var.g(f);
                                                                j56Var.h(3);
                                                                j56Var.j(1);
                                                                j56Var.l(null);
                                                                p86Var.q.A(j11, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                j56Var.m(0L, d26.P(j11), 0.0f);
                                                                qt.t(p86Var, j56Var);
                                                                Trace.endSection();
                                                            }
                                                        }
                                                        if (z2) {
                                                            this.K = i16Var;
                                                        }
                                                        this.L = l16Var;
                                                        this.I = true;
                                                        w(o06Var);
                                                    } else {
                                                        if (f >= 1.0f) {
                                                            Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                            q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                            Trace.endSection();
                                                        } else {
                                                            j56Var = (j56) ((pq6) gy0Var.v).t;
                                                            if (j56Var != null) {
                                                                j56Var = null;
                                                            } else {
                                                                j56Var = null;
                                                            }
                                                            if (j56Var == null) {
                                                                c();
                                                            } else {
                                                                long j12 = a57Var.a;
                                                                Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                j56Var.g(f);
                                                                j56Var.h(3);
                                                                j56Var.j(1);
                                                                j56Var.l(null);
                                                                p86Var.q.A(j12, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                j56Var.m(0L, d26.P(j12), 0.0f);
                                                                qt.t(p86Var, j56Var);
                                                                Trace.endSection();
                                                            }
                                                        }
                                                        if (z2) {
                                                            this.K = i16Var;
                                                        }
                                                        this.L = l16Var;
                                                        this.I = true;
                                                        w(o06Var);
                                                    }
                                                }
                                            }
                                        }
                                        c();
                                    } else {
                                        i16Var2 = this.K;
                                        if (i16Var2 != null) {
                                            wl2Var = new wl2(i16Var2.e);
                                        } else {
                                            wl2Var = null;
                                        }
                                        if (wl2Var == null) {
                                            zA = false;
                                        } else {
                                            zA = ili.a(wl2Var.a, j);
                                        }
                                        if (zA) {
                                            c();
                                        } else {
                                            if (z) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            gy0Var = this.z;
                                            if (z2) {
                                                Trace.beginSection(d26.Q("HazeGlass.source"));
                                                j56VarV = v(p86Var, p86Var2, p06Var);
                                                Trace.endSection();
                                            } else {
                                                j56VarV = ((j56[]) gy0Var.t)[0];
                                                if (j56VarV == null) {
                                                    j56VarV = null;
                                                } else {
                                                    if (j56VarV.s) {
                                                        j56VarV = null;
                                                    }
                                                    if (j56VarV != null) {
                                                        j56VarV = null;
                                                    } else {
                                                        j56VarV = null;
                                                    }
                                                }
                                            }
                                            if (j56VarV == null) {
                                                c();
                                            } else {
                                                k16Var = this.H;
                                                v06Var = v06.A;
                                                if (k16Var == null) {
                                                    gy0Var.getClass();
                                                    boolean zY4 = gy0Var.y(v06.w);
                                                    if (o06Var.b != null) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = true;
                                                    }
                                                    k16Var = new k16(true, true, zY4, true, z3);
                                                }
                                                m16VarG = ual.g(l16Var2, l16Var, z2, k16Var);
                                                if (l16Var2 != null) {
                                                    z4 = true;
                                                } else {
                                                    z4 = true;
                                                }
                                                if (z2) {
                                                    Trace.beginSection(d26.Q("HazeGlass.optical"));
                                                    j56VarS = s(p86Var, j56VarV, p06Var, o06Var.a);
                                                    Trace.endSection();
                                                    if (j56VarS == null) {
                                                        c();
                                                    } else {
                                                        if (m16VarG.e) {
                                                            Trace.beginSection(d26.Q("HazeGlass.rim"));
                                                            vz5Var2 = vz5Var;
                                                            woiVarU = u(p86Var, vz5Var2, o06Var);
                                                            Trace.endSection();
                                                        } else {
                                                            vz5Var2 = vz5Var;
                                                            woiVarU = woi.a;
                                                            if (o06Var.b != null) {
                                                                gy0Var.getClass();
                                                                if (!gy0Var.y(v06Var)) {
                                                                    woiVarU = null;
                                                                }
                                                            }
                                                        }
                                                        if (woiVarU == null) {
                                                            c();
                                                        } else if (jz5Var.a()) {
                                                            if (f >= 1.0f) {
                                                                Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                                q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                Trace.endSection();
                                                            } else {
                                                                j56Var = (j56) ((pq6) gy0Var.v).t;
                                                                if (j56Var != null) {
                                                                    j56Var = null;
                                                                } else {
                                                                    j56Var = null;
                                                                }
                                                                if (j56Var == null) {
                                                                    c();
                                                                } else {
                                                                    long j13 = a57Var.a;
                                                                    Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                    j56Var.g(f);
                                                                    j56Var.h(3);
                                                                    j56Var.j(1);
                                                                    j56Var.l(null);
                                                                    p86Var.q.A(j13, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                    j56Var.m(0L, d26.P(j13), 0.0f);
                                                                    qt.t(p86Var, j56Var);
                                                                    Trace.endSection();
                                                                }
                                                            }
                                                            if (z2) {
                                                                this.K = i16Var;
                                                            }
                                                            this.L = l16Var;
                                                            this.I = true;
                                                            w(o06Var);
                                                        } else {
                                                            if (f >= 1.0f) {
                                                                Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                                q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                Trace.endSection();
                                                            } else {
                                                                j56Var = (j56) ((pq6) gy0Var.v).t;
                                                                if (j56Var != null) {
                                                                    j56Var = null;
                                                                } else {
                                                                    j56Var = null;
                                                                }
                                                                if (j56Var == null) {
                                                                    c();
                                                                } else {
                                                                    long j14 = a57Var.a;
                                                                    Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                    j56Var.g(f);
                                                                    j56Var.h(3);
                                                                    j56Var.j(1);
                                                                    j56Var.l(null);
                                                                    p86Var.q.A(j14, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                    j56Var.m(0L, d26.P(j14), 0.0f);
                                                                    qt.t(p86Var, j56Var);
                                                                    Trace.endSection();
                                                                }
                                                            }
                                                            if (z2) {
                                                                this.K = i16Var;
                                                            }
                                                            this.L = l16Var;
                                                            this.I = true;
                                                            w(o06Var);
                                                        }
                                                    }
                                                } else {
                                                    Trace.beginSection(d26.Q("HazeGlass.optical"));
                                                    j56VarS = s(p86Var, j56VarV, p06Var, o06Var.a);
                                                    Trace.endSection();
                                                    if (j56VarS == null) {
                                                        c();
                                                    } else {
                                                        if (m16VarG.e) {
                                                            Trace.beginSection(d26.Q("HazeGlass.rim"));
                                                            vz5Var2 = vz5Var;
                                                            woiVarU = u(p86Var, vz5Var2, o06Var);
                                                            Trace.endSection();
                                                        } else {
                                                            vz5Var2 = vz5Var;
                                                            woiVarU = woi.a;
                                                            if (o06Var.b != null) {
                                                                gy0Var.getClass();
                                                                if (!gy0Var.y(v06Var)) {
                                                                    woiVarU = null;
                                                                }
                                                            }
                                                        }
                                                        if (woiVarU == null) {
                                                            c();
                                                        } else if (jz5Var.a()) {
                                                            if (f >= 1.0f) {
                                                                Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                                q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                Trace.endSection();
                                                            } else {
                                                                j56Var = (j56) ((pq6) gy0Var.v).t;
                                                                if (j56Var != null) {
                                                                    j56Var = null;
                                                                } else {
                                                                    j56Var = null;
                                                                }
                                                                if (j56Var == null) {
                                                                    c();
                                                                } else {
                                                                    long j15 = a57Var.a;
                                                                    Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                    j56Var.g(f);
                                                                    j56Var.h(3);
                                                                    j56Var.j(1);
                                                                    j56Var.l(null);
                                                                    p86Var.q.A(j15, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                    j56Var.m(0L, d26.P(j15), 0.0f);
                                                                    qt.t(p86Var, j56Var);
                                                                    Trace.endSection();
                                                                }
                                                            }
                                                            if (z2) {
                                                                this.K = i16Var;
                                                            }
                                                            this.L = l16Var;
                                                            this.I = true;
                                                            w(o06Var);
                                                        } else {
                                                            if (f >= 1.0f) {
                                                                Trace.beginSection(d26.Q("HazeGlass.compose"));
                                                                q(p86Var, j56VarS, p86Var2, p06Var, 1.0f);
                                                                Trace.endSection();
                                                            } else {
                                                                j56Var = (j56) ((pq6) gy0Var.v).t;
                                                                if (j56Var != null) {
                                                                    j56Var = null;
                                                                } else {
                                                                    j56Var = null;
                                                                }
                                                                if (j56Var == null) {
                                                                    c();
                                                                } else {
                                                                    long j16 = a57Var.a;
                                                                    Trace.beginSection(d26.Q("HazeGlass.groupAlpha"));
                                                                    j56Var.g(f);
                                                                    j56Var.h(3);
                                                                    j56Var.j(1);
                                                                    j56Var.l(null);
                                                                    p86Var.q.A(j16, new tid(this, j56VarS, p86Var2, p06Var), j56Var);
                                                                    j56Var.m(0L, d26.P(j16), 0.0f);
                                                                    qt.t(p86Var, j56Var);
                                                                    Trace.endSection();
                                                                }
                                                            }
                                                            if (z2) {
                                                                this.K = i16Var;
                                                            }
                                                            this.L = l16Var;
                                                            this.I = true;
                                                            w(o06Var);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        c();
                                    }
                                } catch (Throwable th5) {
                                    c();
                                    throw th5;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            Trace.endSection();
            throw th6;
        }
    }

    @Override // defpackage.e16
    public final boolean g() {
        j56 j56Var;
        jz5 jz5Var = this.E;
        boolean z = (this.F == null || jz5Var == null || !jz5Var.a()) ? false : true;
        if (this.I) {
            gy0 gy0Var = this.z;
            gy0Var.getClass();
            if (gy0Var.y(v06.w)) {
                vz5 vz5Var = this.B;
                if ((!bki.W(vz5Var != null ? vz5Var.f : 1.0f) || ((j56Var = (j56) ((pq6) gy0Var.v).t) != null && !j56Var.s)) && (!z || gy0Var.y(v06.F))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.e16
    public final void h(w86 w86Var, gji gjiVar) {
        w86Var.getClass();
        v06[] v06VarArr = kz5.a;
        if (gjiVar == gji.t || gjiVar.a() >= gji.v.a()) {
            f56 f56VarQ = this.A;
            if (f56VarQ == null) {
                f56VarQ = rn3.Q(w86Var.a);
            }
            y(this, f56VarQ, false, 2);
            w86Var.b();
        }
    }

    @Override // defpackage.e16
    public final boolean i() {
        return true;
    }

    @Override // defpackage.e16
    public final void j(iz5 iz5Var) {
        iz5Var.getClass();
        boolean z = iz5Var.b;
        f56 f56Var = this.A;
        if (f56Var == null) {
            return;
        }
        gy0 gy0Var = this.z;
        if (((j56[]) gy0Var.t)[9] != null) {
            ((pq6) gy0Var.v).I(f56Var);
        }
        x(z, f56Var);
        v70 v70Var = this.n;
        v70Var.u = null;
        v70Var.v = null;
        v70Var.w = null;
        v70 v70Var2 = this.o;
        v70Var2.u = null;
        v70Var2.v = null;
        v70Var2.w = null;
        v70 v70Var3 = this.p;
        v70Var3.u = null;
        v70Var3.v = null;
        v70Var3.w = null;
        if (!z) {
            v70 v70Var4 = this.q;
            v70Var4.u = null;
            v70Var4.v = null;
            v70Var4.w = null;
        }
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.H = null;
    }

    @Override // defpackage.e16
    public final void k(p86 p86Var, p86 p86Var2) {
        gy0 gy0Var = this.z;
        this.J = false;
        h16 h16Var = this.a;
        vz5 vz5Var = h16Var.C;
        if (!(h16Var.B instanceof l06) || vz5Var == null) {
            y(this, null, false, 3);
            return;
        }
        iz5 iz5Var = vz5Var.c;
        boolean z = iz5Var.b;
        p06 p06Var = vz5Var.a;
        jz5 jz5Var = vz5Var.b;
        Trace.beginSection("HazeGlass.prepareEffects");
        try {
            o06 o06VarR = r(vz5Var, false);
            Trace.endSection();
            zy5 zy5VarU = z ? zsk.U(p06Var, jz5Var, iz5Var) : null;
            Trace.beginSection("HazeGlass.prepareLayers");
            try {
                long jL = d26.L(p06Var.a.a);
                f56 f56VarQ = rn3.Q(p86Var2.t);
                this.A = f56VarQ;
                a57 a57Var = (a57) gy0Var.w;
                if (!(a57Var == null ? false : a57.b(a57Var.a, jL))) {
                    p();
                    gy0Var.w = new a57(jL);
                    m();
                    o();
                }
                w(o06VarR);
                boolean z2 = o06VarR.b != null;
                gy0Var.F(v06.t, f56VarQ);
                gy0Var.F(v06.u, f56VarQ);
                gy0Var.F(v06.v, f56VarQ);
                gy0Var.F(v06.x, f56VarQ);
                gy0Var.F(v06.y, f56VarQ);
                gy0Var.F(v06.z, f56VarQ);
                v06 v06Var = v06.A;
                if (!z2) {
                    gy0Var.F(v06Var, f56VarQ);
                    p();
                }
                x(z, f56VarQ);
                pq6 pq6Var = (pq6) gy0Var.v;
                boolean z3 = vz5Var.g != null;
                f56VarQ.getClass();
                if (z3) {
                    j56 j56Var = (j56) pq6Var.t;
                    if (j56Var == null || j56Var.s) {
                        pq6Var.t = f56VarQ.b();
                        pq6Var.u = f56VarQ;
                    }
                } else {
                    pq6Var.I(f56VarQ);
                }
                gy0Var.p(v06.q, f56VarQ);
                gy0Var.p(v06.w, f56VarQ);
                if (z2) {
                    gy0Var.p(v06Var, f56VarQ);
                }
                gy0Var.F(v06.B, f56VarQ);
                gy0Var.F(v06.C, f56VarQ);
                gy0Var.F(v06.D, f56VarQ);
                gy0Var.F(v06.E, f56VarQ);
                v06 v06Var2 = v06.F;
                if (z) {
                    gy0Var.p(v06Var2, f56VarQ);
                } else {
                    gy0Var.F(v06Var2, f56VarQ);
                }
                Trace.endSection();
                if (zy5VarU != null && vz5Var.c.b) {
                    j56 j56Var2 = ((j56[]) gy0Var.t)[13];
                    if (j56Var2 != null) {
                        z(j56Var2, ual.Y((yy5) this.q.u, zy5VarU.c, p06Var.j, p06Var.x), zy5VarU.d);
                    } else {
                        ds.r("Required value was null.");
                    }
                }
                this.B = vz5Var;
                this.C = p06Var;
                this.D = o06VarR;
                this.E = jz5Var;
                this.F = zy5VarU;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    @Override // defpackage.e16
    public final void l(p86 p86Var, p86 p86Var2) {
        p06 p06Var;
        ysf ysfVar;
        p86 p86Var3;
        p86 p86Var4;
        zy5 zy5Var;
        j56 j56Var;
        Trace.beginSection("HazeGlass.compose");
        try {
            vz5 vz5Var = this.B;
            if (vz5Var != null && (p06Var = this.C) != null) {
                jy5 jy5Var = p06Var.a;
                long j = jy5Var.c;
                if (s06.Z(j)) {
                    ysfVar = new ysf(j);
                } else {
                    c();
                    ysfVar = null;
                }
                if (ysfVar != null && (this.I || this.J)) {
                    jz5 jz5Var = this.E;
                    gy0 gy0Var = this.z;
                    if (jz5Var == null) {
                        p86Var3 = p86Var2;
                    } else {
                        if (!jz5Var.a()) {
                            jz5Var = null;
                        }
                        if (jz5Var == null || (zy5Var = this.F) == null || (j56Var = ((j56[]) gy0Var.t)[13]) == null) {
                            p86Var3 = p86Var2;
                        } else {
                            if (j56Var.s) {
                                j56Var = null;
                            }
                            if (j56Var != null) {
                                float f = vz5Var.f;
                                j56Var.i(false);
                                j56Var.g(f);
                                j56Var.h(3);
                                p86Var3 = p86Var2;
                                rn3.x(p86Var, p86Var3.t.v0 ^ (-9223372034707292160L), jy5Var.c, this.a.k(), new xva(zy5Var, j56Var, (byte) 25));
                            } else {
                                p86Var3 = p86Var2;
                            }
                        }
                    }
                    j56 j56Var2 = ((j56[]) gy0Var.t)[8];
                    if (j56Var2 != null) {
                        if (j56Var2.s) {
                            j56Var2 = null;
                        }
                        if (j56Var2 != null) {
                            if (gs.c(p86Var.E0().H()).isHardwareAccelerated() != this.y) {
                                o06 o06Var = this.D;
                                if (o06Var != null) {
                                    p86Var4 = p86Var;
                                    if (u(p86Var4, vz5Var, o06Var) == null) {
                                    }
                                }
                            } else {
                                p86Var4 = p86Var;
                            }
                            q(p86Var4, j56Var2, p86Var3, p06Var, vz5Var.f);
                        }
                    }
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void m() {
        this.r.q = null;
        v70 v70Var = this.n;
        v70Var.x = null;
        n();
        this.u = null;
        this.v = null;
        v70 v70Var2 = this.q;
        v70Var2.x = null;
        v70Var.u = null;
        v70Var.v = null;
        v70Var.w = null;
        v70 v70Var3 = this.o;
        v70Var3.u = null;
        v70Var3.v = null;
        v70Var3.w = null;
        v70 v70Var4 = this.p;
        v70Var4.u = null;
        v70Var4.v = null;
        v70Var4.w = null;
        v70Var2.u = null;
        v70Var2.v = null;
        v70Var2.w = null;
    }

    public final void n() {
        this.s.q = null;
        this.t.q = null;
        this.o.x = null;
        this.p.x = null;
    }

    public final void o() {
        this.I = false;
        this.J = false;
        this.K = null;
        this.L = null;
    }

    public final void p() {
        this.w = null;
        this.x = null;
        this.y = false;
    }

    public final void q(ph4 ph4Var, j56 j56Var, p86 p86Var, p06 p06Var, float f) {
        h16 h16Var = this.a;
        j56Var.i(h16Var.k());
        j56Var.g(f);
        rn3.x(ph4Var, p86Var.t.v0 ^ (-9223372034707292160L), p06Var.a.c, h16Var.k(), new h56(j56Var, (byte) 1));
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0219  */
    /* JADX WARN: Code duplicated, block: B:108:0x0224  */
    /* JADX WARN: Code duplicated, block: B:113:0x0233  */
    /* JADX WARN: Code duplicated, block: B:115:0x0236  */
    /* JADX WARN: Code duplicated, block: B:122:0x0253  */
    /* JADX WARN: Code duplicated, block: B:126:0x026c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0276  */
    /* JADX WARN: Code duplicated, block: B:131:0x027a  */
    /* JADX WARN: Code duplicated, block: B:137:0x028d  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:157:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX WARN: Code duplicated, block: B:56:0x010f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    /* JADX WARN: Code duplicated, block: B:62:0x0143  */
    /* JADX WARN: Code duplicated, block: B:65:0x0149  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ae  */
    public final o06 r(vz5 vz5Var, boolean z) {
        oy5 oy5Var;
        float f;
        jy5 jy5Var;
        i06 i06Var;
        wl2 wl2Var;
        boolean z2;
        boolean z3;
        final ly5 ly5Var;
        ly5 ly5Var2;
        boolean zI;
        boolean z4;
        RenderEffect renderEffectB;
        final RenderEffect renderEffect;
        x3a x3aVar;
        boolean z5;
        i2b i2bVar;
        RenderEffect renderEffectB2;
        vv vvVar;
        vv vvVarB;
        yh1 yh1Var;
        RenderEffect renderEffectB3;
        RenderEffect renderEffect2;
        RenderEffect renderEffectI;
        char c;
        int i;
        long j;
        Shader shaderB;
        RenderEffect renderEffectA;
        p06 p06Var = vz5Var.a;
        sz5 sz5Var = vz5Var.i;
        iz5 iz5Var = vz5Var.c;
        z06 z06Var = vz5Var.k;
        String str = "HazeGlass.createRenderEffect";
        if (!e77.i(z06Var, this.d)) {
            if (z06Var != null) {
                x3a x3aVarB = this.e;
                if (x3aVarB == null) {
                    Trace.beginSection("HazeGlass.createRenderEffect");
                    try {
                        x3aVarB = zid.b((sjb) wid.o.getValue(), new String[]{"content"}, new RenderEffect[]{null});
                        Trace.endSection();
                        this.e = x3aVarB;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                vv vvVar2 = (vv) x3aVarB;
                w0d w0dVar = vvVar2.b;
                wid.h(w0dVar, z06Var, this.b);
                renderEffectA = vvVar2.d.a(w0dVar, vvVar2.a, vvVar2.c);
            } else {
                renderEffectA = null;
            }
            this.h = renderEffectA;
            this.d = z06Var;
        }
        p06 p06Var2 = vz5Var.a;
        long j2 = p06Var2.h;
        vv vvVar3 = null;
        wl2 wl2Var2 = (!z || wl2.d(j2) <= 0.0f) ? null : new wl2(j2);
        jz5 jz5Var = iz5Var.a ? vz5Var.b : null;
        oy5 oy5Var2 = this.i;
        if (oy5Var2 == null || this.m == null) {
            hy5 hy5Var = vz5Var.h;
            f = p06Var2.f;
            jy5Var = sz5Var.a;
            i06Var = vz5Var.j;
            oy5Var = new oy5(hy5Var, f, sz5Var, i06Var, jz5Var, wl2Var2);
            wl2Var = wl2Var2;
            z2 = iz5Var.a;
            zj7 zj7Var = wid.a;
            if (i06Var != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ly5Var = new ly5(hy5Var, f, z2, z3, wl2Var);
            boolean z6 = z3;
            ly5Var2 = this.k;
            zI = e77.i(ly5Var2, ly5Var);
            if (ly5Var2 == null && ly5Var2.c == z2 && ly5Var2.d == z6) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (zI) {
                renderEffectB = null;
            } else {
                j = jy5Var.a;
                if (wl2Var != null) {
                    shaderB = new fv7(bn1.O(wl2Var, wl2Var), null, 0L, 9187343241974906880L).b(j);
                } else {
                    shaderB = null;
                }
                if (shaderB != null) {
                    renderEffectB = ad4.b(3, ad4.f(shaderB), ad4.e(0.0f, 0.0f, null, 12));
                } else {
                    renderEffectB = null;
                }
            }
            if (zI) {
                z4 = z4;
                str = "HazeGlass.createRenderEffect";
                vvVar3 = null;
                renderEffect = null;
            } else {
                long j3 = jy5Var.a;
                if (f > 1.0E-4f || hy5Var == null) {
                    z4 = z4;
                    str = "HazeGlass.createRenderEffect";
                    vvVar3 = null;
                    renderEffect2 = renderEffectB;
                } else {
                    t7e t7eVar = hy5Var.a;
                    if (!t7eVar.d && t7eVar.e.b.isEmpty() && t7eVar.f.b.isEmpty()) {
                        t7eVar = null;
                    }
                    if (t7eVar != null) {
                        if (t7eVar.d) {
                            try {
                                float f2 = t7eVar.b;
                                renderEffectI = nal.i(renderEffectB, ad4.c(f2, f2, 0, renderEffectB, 16), f);
                                z4 = z4;
                                str = "HazeGlass.createRenderEffect";
                            } catch (xid e) {
                                throw e;
                            } catch (RuntimeException e2) {
                                throw new xid("Unable to construct a runtime shader render effect", e2);
                            }
                        } else {
                            xfl xflVar = this.l;
                            if (xflVar == null) {
                                Trace.beginSection("HazeGlass.createRenderEffect");
                                c = 0;
                                try {
                                    vv vvVarA = wid.a(true, false);
                                    Trace.endSection();
                                    Trace.beginSection("HazeGlass.createRenderEffect");
                                    try {
                                        vv vvVarA2 = wid.a(false, false);
                                        Trace.endSection();
                                        i = 1;
                                        xflVar = new xfl(false, vvVarA, vvVarA2, (byte) 1);
                                        this.l = xflVar;
                                    } catch (Throwable th2) {
                                        Trace.endSection();
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            } else {
                                if (xflVar.i()) {
                                    xflVar = null;
                                }
                                if (xflVar != null) {
                                    c = 0;
                                    i = 1;
                                } else {
                                    Trace.beginSection("HazeGlass.createRenderEffect");
                                    c = 0;
                                    vv vvVarA3 = wid.a(true, false);
                                    Trace.endSection();
                                    Trace.beginSection("HazeGlass.createRenderEffect");
                                    vv vvVarA4 = wid.a(false, false);
                                    Trace.endSection();
                                    i = 1;
                                    xflVar = new xfl(false, vvVarA3, vvVarA4, (byte) 1);
                                    this.l = xflVar;
                                }
                            }
                            xfl xflVar2 = xflVar;
                            x3a x3aVarH = xflVar2.h();
                            RenderEffect[] renderEffectArr = new RenderEffect[i];
                            renderEffectArr[c] = renderEffectB;
                            t7e t7eVar2 = t7eVar;
                            RenderEffect renderEffectA2 = ((vv) x3aVarH).a(renderEffectArr, new rid((byte) 0, j3, r4, t7eVar2, vvVar3));
                            x3a x3aVarJ = xflVar2.j();
                            RenderEffect[] renderEffectArr2 = new RenderEffect[i];
                            renderEffectArr2[c] = renderEffectA2;
                            renderEffectI = nal.i(renderEffectB, ((vv) x3aVarJ).a(renderEffectArr2, new rid((byte) 1, j3, hy5Var, t7eVar2, vvVar3)), f);
                        }
                        renderEffect2 = renderEffectI;
                    } else {
                        z4 = z4;
                        str = "HazeGlass.createRenderEffect";
                        vvVar3 = null;
                        renderEffect2 = renderEffectB;
                    }
                }
                renderEffect = renderEffect2;
            }
            x3aVar = this.j;
            if (x3aVar != null || z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                et5 et5Var = new et5() { // from class: sid
                    @Override // defpackage.et5
                    public final Object b() {
                        sjb sjbVar;
                        RenderEffect renderEffect3 = renderEffect;
                        ly5 ly5Var3 = ly5Var;
                        boolean z7 = ly5Var3.c;
                        boolean z8 = ly5Var3.d;
                        if (z7) {
                            sjbVar = z8 ? (sjb) wid.c.getValue() : (sjb) wid.e.getValue();
                        } else {
                            sjbVar = z8 ? (sjb) wid.b.getValue() : (sjb) wid.d.getValue();
                        }
                        return zid.b(sjbVar, new String[]{"content"}, new RenderEffect[]{renderEffect3});
                    }
                };
                Trace.beginSection(str);
                try {
                    x3aVar = (x3a) et5Var.b();
                    Trace.endSection();
                    this.j = x3aVar;
                    this.c = vvVar3;
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            }
            if (x3aVar != null) {
                ds.r("Required value was null.");
                return null;
            }
            i2bVar = new i2b(oy5Var, this, (byte) 9);
            if (!zI || z5) {
                renderEffectB2 = ((vv) x3aVar).b(i2bVar);
            } else {
                renderEffectB2 = ((vv) x3aVar).a(new RenderEffect[]{renderEffect}, i2bVar);
            }
            this.k = ly5Var;
            if (i06Var != null) {
                vvVar = this.c;
                if (vvVar == null) {
                    Trace.beginSection(str);
                    try {
                        vvVarB = wid.b(z2, false, renderEffectB);
                        Trace.endSection();
                        this.c = vvVarB;
                    } catch (Throwable th5) {
                        Trace.endSection();
                        throw th5;
                    }
                } else {
                    vvVarB = vvVar;
                }
                yh1Var = new yh1((Object) i06Var, (Object) this, (Object) oy5Var, (byte) 11);
                if (vvVar != null || zI) {
                    renderEffectB3 = vvVarB.b(yh1Var);
                } else {
                    renderEffectB3 = vvVarB.a(new RenderEffect[]{renderEffectB}, yh1Var);
                }
                try {
                    renderEffectB2 = ad4.b(12, renderEffectB2, renderEffectB3);
                } catch (xid e3) {
                    throw e3;
                } catch (RuntimeException e4) {
                    throw new xid("Unable to construct a runtime shader render effect", e4);
                }
            }
            this.m = renderEffectB2;
            this.i = oy5Var;
        } else {
            hy5 hy5Var2 = vz5Var.h;
            float f3 = p06Var2.f;
            i06 i06Var2 = vz5Var.j;
            zj7 zj7Var2 = wid.a;
            if (!e77.i(oy5Var2.a, hy5Var2) || Float.compare(oy5Var2.b, f3) != 0 || !oy5Var2.c.equals(sz5Var) || !e77.i(oy5Var2.d, i06Var2) || !e77.i(oy5Var2.e, jz5Var) || !e77.i(oy5Var2.f, wl2Var2)) {
                hy5 hy5Var3 = vz5Var.h;
                f = p06Var2.f;
                jy5Var = sz5Var.a;
                i06Var = vz5Var.j;
                oy5Var = new oy5(hy5Var3, f, sz5Var, i06Var, jz5Var, wl2Var2);
                wl2Var = wl2Var2;
                z2 = iz5Var.a;
                zj7 zj7Var3 = wid.a;
                if (i06Var != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ly5Var = new ly5(hy5Var3, f, z2, z3, wl2Var);
                boolean z7 = z3;
                ly5Var2 = this.k;
                zI = e77.i(ly5Var2, ly5Var);
                if (ly5Var2 == null) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (zI) {
                    j = jy5Var.a;
                    if (wl2Var != null) {
                        shaderB = new fv7(bn1.O(wl2Var, wl2Var), null, 0L, 9187343241974906880L).b(j);
                    } else {
                        shaderB = null;
                    }
                    if (shaderB != null) {
                        renderEffectB = ad4.b(3, ad4.f(shaderB), ad4.e(0.0f, 0.0f, null, 12));
                    } else {
                        renderEffectB = null;
                    }
                } else {
                    renderEffectB = null;
                }
                if (zI) {
                    long j4 = jy5Var.a;
                    if (f > 1.0E-4f) {
                        z4 = z4;
                        str = "HazeGlass.createRenderEffect";
                        vvVar3 = null;
                        renderEffect2 = renderEffectB;
                    } else {
                        z4 = z4;
                        str = "HazeGlass.createRenderEffect";
                        vvVar3 = null;
                        renderEffect2 = renderEffectB;
                    }
                    renderEffect = renderEffect2;
                } else {
                    z4 = z4;
                    str = "HazeGlass.createRenderEffect";
                    vvVar3 = null;
                    renderEffect = null;
                }
                x3aVar = this.j;
                if (x3aVar != null) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (z5) {
                    et5 et5Var2 = new et5() { // from class: sid
                        @Override // defpackage.et5
                        public final Object b() {
                            sjb sjbVar;
                            RenderEffect renderEffect3 = renderEffect;
                            ly5 ly5Var3 = ly5Var;
                            boolean z8 = ly5Var3.c;
                            boolean z9 = ly5Var3.d;
                            if (z8) {
                                sjbVar = z9 ? (sjb) wid.c.getValue() : (sjb) wid.e.getValue();
                            } else {
                                sjbVar = z9 ? (sjb) wid.b.getValue() : (sjb) wid.d.getValue();
                            }
                            return zid.b(sjbVar, new String[]{"content"}, new RenderEffect[]{renderEffect3});
                        }
                    };
                    Trace.beginSection(str);
                    x3aVar = (x3a) et5Var2.b();
                    Trace.endSection();
                    this.j = x3aVar;
                    this.c = vvVar3;
                }
                if (x3aVar != null) {
                    ds.r("Required value was null.");
                    return null;
                }
                i2bVar = new i2b(oy5Var, this, (byte) 9);
                if (zI) {
                    renderEffectB2 = ((vv) x3aVar).b(i2bVar);
                } else {
                    renderEffectB2 = ((vv) x3aVar).b(i2bVar);
                }
                this.k = ly5Var;
                if (i06Var != null) {
                    vvVar = this.c;
                    if (vvVar == null) {
                        Trace.beginSection(str);
                        vvVarB = wid.b(z2, false, renderEffectB);
                        Trace.endSection();
                        this.c = vvVarB;
                    } else {
                        vvVarB = vvVar;
                    }
                    yh1Var = new yh1((Object) i06Var, (Object) this, (Object) oy5Var, (byte) 11);
                    if (vvVar != null) {
                        renderEffectB3 = vvVarB.b(yh1Var);
                    } else {
                        renderEffectB3 = vvVarB.b(yh1Var);
                    }
                    renderEffectB2 = ad4.b(12, renderEffectB2, renderEffectB3);
                }
                this.m = renderEffectB2;
                this.i = oy5Var;
            }
        }
        RenderEffect renderEffect3 = this.m;
        if (renderEffect3 != null) {
            return new o06(renderEffect3, this.h);
        }
        ds.r("Required value was null.");
        return null;
    }

    public final j56 s(p86 p86Var, j56 j56Var, p06 p06Var, RenderEffect renderEffect) {
        j56 j56Var2 = ((j56[]) this.z.t)[4];
        if (j56Var2 != null) {
            j56 j56Var3 = !j56Var2.s ? j56Var2 : null;
            if (j56Var3 != null) {
                j56Var.g(1.0f);
                j56Var.h(3);
                j56Var3.g(1.0f);
                j56Var3.h(3);
                j56Var3.j(0);
                renderEffect.getClass();
                j56Var3.l(new bx(renderEffect));
                long jL = d26.L(p06Var.a.a);
                p86Var.q.A(jL, new uo1(j56Var, (byte) 6), j56Var3);
                j56Var3.m(0L, d26.P(jL), 0.0f);
                return j56Var3;
            }
        }
        return null;
    }

    public final j56 t(p86 p86Var, yy5 yy5Var, zy5 zy5Var) {
        j56 j56Var = ((j56[]) this.z.t)[13];
        if (j56Var != null) {
            j56 j56Var2 = !j56Var.s ? j56Var : null;
            if (j56Var2 != null) {
                j56Var2.g(1.0f);
                j56Var2.h(3);
                jz5 jz5Var = zy5Var.d;
                w47 w47Var = zy5Var.a;
                z(j56Var2, yy5Var, jz5Var);
                if (j56Var2 == this.u && a57.a(w47Var.c(), this.v)) {
                    return j56Var2;
                }
                long jC = w47Var.c();
                p86Var.q.A(jC, new rt((byte) 29), j56Var2);
                j56Var2.m(0L, d26.P(jC), 0.0f);
                this.u = j56Var2;
                this.v = new a57(w47Var.c());
                return j56Var2;
            }
        }
        return null;
    }

    public final woi u(p86 p86Var, vz5 vz5Var, o06 o06Var) {
        j56 j56Var;
        pe8 pe8Var;
        p06 p06Var = vz5Var.a;
        jy5 jy5Var = p06Var.a;
        RenderEffect renderEffect = o06Var.b;
        woi woiVar = woi.a;
        if (renderEffect != null) {
            j56 j56Var2 = ((j56[]) this.z.t)[8];
            if (j56Var2 != null) {
                j56 j56Var3 = !j56Var2.s ? j56Var2 : null;
                if (j56Var3 != null) {
                    z06 z06Var = vz5Var.k;
                    if (z06Var == null) {
                        float f = p06Var.d;
                        j56 j56Var4 = j56Var3;
                        long j = p06Var.e;
                        float f2 = p06Var.v;
                        float f3 = p06Var.j;
                        mb3 mb3Var = p06Var.x;
                        long j2 = p06Var.y;
                        float f4 = p06Var.z;
                        j56Var = j56Var4;
                        z06Var = new z06(jy5Var, f, j, f2, f3, mb3Var, j2, f4);
                    } else {
                        j56Var = j56Var3;
                    }
                    boolean zIsHardwareAccelerated = gs.c(p86Var.E0().H()).isHardwareAccelerated();
                    j56Var.g(1.0f);
                    if (j56Var != this.w || !z06Var.equals(this.x) || zIsHardwareAccelerated != this.y) {
                        if (!this.g) {
                            a16 a16Var = (a16) ny5.a.getValue();
                            if (a16Var != null) {
                                RuntimeShader runtimeShader = a16Var.a;
                                yo1 yo1Var = a16Var.b;
                                pe8Var = new pe8();
                                pe8Var.q = yo1Var;
                                pe8Var.t = new b16(runtimeShader);
                            } else {
                                pe8Var = null;
                            }
                            this.f = pe8Var;
                            this.g = true;
                        }
                        long jL = d26.L(jy5Var.a);
                        pe8 pe8Var2 = this.f;
                        j1d j1dVar = new j1d();
                        p86Var.q.A(jL, new y06(zIsHardwareAccelerated, pe8Var2, z06Var, j1dVar), j56Var);
                        j56Var.m(0L, d26.P(jL), 0.0f);
                        if (j1dVar.q) {
                            renderEffect = null;
                        }
                        j56Var.l(renderEffect != null ? new bx(renderEffect) : null);
                        this.w = j56Var;
                        this.x = z06Var;
                        this.y = zIsHardwareAccelerated;
                        return woiVar;
                    }
                }
            }
            return null;
        }
        return woiVar;
    }

    public final j56 v(p86 p86Var, p86 p86Var2, p06 p06Var) {
        c96 c96Var = p86Var2.t;
        boolean zF1 = c96Var.F1();
        gy0 gy0Var = this.z;
        if (!zF1) {
            j56 j56Var = ((j56[]) gy0Var.t)[0];
            if (j56Var != null) {
                if (j56Var.s) {
                    j56Var = null;
                }
                if (j56Var != null && this.I) {
                    return j56Var;
                }
            }
            return null;
        }
        j56 j56VarW = rn3.w(p86Var, p86Var2, p06Var.h, p06Var.a.d, c96Var.u0, ((j56[]) gy0Var.t)[0], 64);
        if (j56VarW == null) {
            return null;
        }
        f56 f56VarQ = rn3.Q(c96Var);
        f56VarQ.getClass();
        if (((j56[]) gy0Var.t)[0] != j56VarW) {
            gy0Var.G(v06.q, j56VarW);
            ((f56[]) gy0Var.u)[0] = f56VarQ;
        }
        return j56VarW;
    }

    public final void w(o06 o06Var) {
        gy0 gy0Var = this.z;
        gy0Var.getClass();
        this.G = gy0Var.y(v06.q);
        this.H = new k16(true, true, gy0Var.y(v06.w), true, o06Var.b == null || gy0Var.y(v06.A));
    }

    public final void x(boolean z, f56 f56Var) {
        gy0 gy0Var = this.z;
        gy0Var.getClass();
        gy0Var.F(v06.B, f56Var);
        this.r.q = null;
        this.n.x = null;
        gy0Var.F(v06.C, f56Var);
        gy0Var.F(v06.D, f56Var);
        gy0Var.F(v06.E, f56Var);
        n();
        if (z) {
            return;
        }
        gy0Var.getClass();
        gy0Var.F(v06.F, f56Var);
        this.u = null;
        this.v = null;
        this.q.x = null;
    }

    public final void z(j56 j56Var, yy5 yy5Var, jz5 jz5Var) {
        bx bxVar;
        v70 v70Var = this.q;
        x3a x3aVar = (x3a) v70Var.t;
        if (x3aVar == null) {
            x3aVar = (x3a) ((x06) v70Var.q).b();
            v70Var.t = x3aVar;
        }
        if (!yy5Var.equals(v70Var.u) || !jz5Var.equals((jz5) v70Var.v) || (bxVar = (bx) v70Var.w) == null) {
            bxVar = new bx(((vv) x3aVar).b(new wy(yy5Var, jz5Var, this)));
            v70Var.w = bxVar;
            v70Var.u = yy5Var;
            v70Var.v = jz5Var;
        } else if (j56Var == ((j56) v70Var.x)) {
            return;
        }
        if (bxVar == null) {
            ds.r("Required value was null.");
        } else {
            j56Var.l(bxVar);
            v70Var.x = j56Var;
        }
    }
}
