package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class rof extends vmg {
    public final vof b;
    public final gjf c;
    public final jkf d;
    public final kgf e;
    public final lpf f;
    public final cof g;
    public final zsg h;
    public final rpf i;
    public final a5f j;
    public final xof k;
    public final qef l;
    public final oqc m;
    public final qgh n;
    public final ef8 o;

    public rof(vof vofVar, gjf gjfVar, jkf jkfVar, kgf kgfVar, lpf lpfVar, cof cofVar, zsg zsgVar, rpf rpfVar, a5f a5fVar, xof xofVar, qef qefVar, oqc oqcVar, qgh qghVar) {
        vofVar.getClass();
        gjfVar.getClass();
        jkfVar.getClass();
        kgfVar.getClass();
        lpfVar.getClass();
        cofVar.getClass();
        zsgVar.getClass();
        rpfVar.getClass();
        a5fVar.getClass();
        xofVar.getClass();
        qefVar.getClass();
        oqcVar.getClass();
        qghVar.getClass();
        this.b = vofVar;
        this.c = gjfVar;
        this.d = jkfVar;
        this.e = kgfVar;
        this.f = lpfVar;
        this.g = cofVar;
        this.h = zsgVar;
        this.i = rpfVar;
        this.j = a5fVar;
        this.k = xofVar;
        this.l = qefVar;
        this.m = oqcVar;
        this.n = qghVar;
        this.o = new ef8("SimklSyncOrchestrator");
        ov0 ov0Var = wv0.Companion;
    }

    @Override // defpackage.vmg, defpackage.y01
    public final rg5 c() {
        return new c83(rn3.s(this.a), this.m.b, new b9((byte) 10), (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:105:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:108:0x03fc A[Catch: all -> 0x0719, TryCatch #2 {all -> 0x0719, blocks: (B:112:0x0436, B:114:0x0445, B:106:0x03f6, B:108:0x03fc, B:109:0x0401, B:97:0x03bf, B:99:0x03ca, B:101:0x03d0, B:103:0x03dc), top: B:215:0x03bf }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0432  */
    /* JADX WARN: Code duplicated, block: B:114:0x0445 A[Catch: all -> 0x0719, TRY_LEAVE, TryCatch #2 {all -> 0x0719, blocks: (B:112:0x0436, B:114:0x0445, B:106:0x03f6, B:108:0x03fc, B:109:0x0401, B:97:0x03bf, B:99:0x03ca, B:101:0x03d0, B:103:0x03dc), top: B:215:0x03bf }] */
    /* JADX WARN: Code duplicated, block: B:116:0x044c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0487  */
    /* JADX WARN: Code duplicated, block: B:123:0x04ad A[Catch: all -> 0x0715, TryCatch #1 {all -> 0x0715, blocks: (B:135:0x0543, B:137:0x055a, B:128:0x04ee, B:130:0x04ff, B:132:0x0505, B:121:0x049a, B:123:0x04ad, B:125:0x04b3, B:117:0x044d), top: B:213:0x044d }] */
    /* JADX WARN: Code duplicated, block: B:124:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:127:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:130:0x04ff A[Catch: all -> 0x0715, TryCatch #1 {all -> 0x0715, blocks: (B:135:0x0543, B:137:0x055a, B:128:0x04ee, B:130:0x04ff, B:132:0x0505, B:121:0x049a, B:123:0x04ad, B:125:0x04b3, B:117:0x044d), top: B:213:0x044d }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0504  */
    /* JADX WARN: Code duplicated, block: B:134:0x053a  */
    /* JADX WARN: Code duplicated, block: B:137:0x055a A[Catch: all -> 0x0715, TRY_LEAVE, TryCatch #1 {all -> 0x0715, blocks: (B:135:0x0543, B:137:0x055a, B:128:0x04ee, B:130:0x04ff, B:132:0x0505, B:121:0x049a, B:123:0x04ad, B:125:0x04b3, B:117:0x044d), top: B:213:0x044d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x058f A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0595 A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x05a2 A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x05a6 A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x05ce A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x05d2 A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x05ff A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0635  */
    /* JADX WARN: Code duplicated, block: B:163:0x0646 A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x064d A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0673  */
    /* JADX WARN: Code duplicated, block: B:170:0x0680 A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0688  */
    /* JADX WARN: Code duplicated, block: B:172:0x068b  */
    /* JADX WARN: Code duplicated, block: B:175:0x069d A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:182:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:185:0x06e4 A[Catch: all -> 0x0711, TryCatch #0 {all -> 0x0711, blocks: (B:183:0x06d2, B:185:0x06e4, B:189:0x06ef, B:193:0x06fa, B:168:0x0678, B:170:0x0680, B:173:0x068d, B:175:0x069d, B:179:0x06a6, B:161:0x063e, B:163:0x0646, B:165:0x064d, B:154:0x05f7, B:155:0x05f9, B:157:0x05ff, B:158:0x0604, B:149:0x05cb, B:141:0x058c, B:139:0x0586, B:142:0x058f, B:144:0x0595, B:145:0x05a2, B:147:0x05a6, B:150:0x05ce, B:152:0x05d2), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:191:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:192:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:196:0x0707  */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x002b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0322 A[Catch: all -> 0x071c, TryCatch #3 {all -> 0x071c, blocks: (B:13:0x0054, B:16:0x007b, B:19:0x00a7, B:22:0x00d3, B:25:0x0101, B:28:0x012f, B:31:0x0169, B:35:0x01ad, B:38:0x01f1, B:42:0x0221, B:45:0x023f, B:48:0x025d, B:90:0x039b, B:95:0x03a8, B:51:0x0270, B:88:0x0382, B:54:0x0281, B:78:0x031a, B:80:0x0322, B:81:0x0349, B:83:0x034f, B:86:0x036d, B:57:0x0291, B:75:0x02e7, B:60:0x0299, B:72:0x02d5, B:63:0x02a1, B:65:0x02c4, B:67:0x02c8), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0349 A[Catch: all -> 0x071c, TryCatch #3 {all -> 0x071c, blocks: (B:13:0x0054, B:16:0x007b, B:19:0x00a7, B:22:0x00d3, B:25:0x0101, B:28:0x012f, B:31:0x0169, B:35:0x01ad, B:38:0x01f1, B:42:0x0221, B:45:0x023f, B:48:0x025d, B:90:0x039b, B:95:0x03a8, B:51:0x0270, B:88:0x0382, B:54:0x0281, B:78:0x031a, B:80:0x0322, B:81:0x0349, B:83:0x034f, B:86:0x036d, B:57:0x0291, B:75:0x02e7, B:60:0x0299, B:72:0x02d5, B:63:0x02a1, B:65:0x02c4, B:67:0x02c8), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x034f A[Catch: all -> 0x071c, TRY_LEAVE, TryCatch #3 {all -> 0x071c, blocks: (B:13:0x0054, B:16:0x007b, B:19:0x00a7, B:22:0x00d3, B:25:0x0101, B:28:0x012f, B:31:0x0169, B:35:0x01ad, B:38:0x01f1, B:42:0x0221, B:45:0x023f, B:48:0x025d, B:90:0x039b, B:95:0x03a8, B:51:0x0270, B:88:0x0382, B:54:0x0281, B:78:0x031a, B:80:0x0322, B:81:0x0349, B:83:0x034f, B:86:0x036d, B:57:0x0291, B:75:0x02e7, B:60:0x0299, B:72:0x02d5, B:63:0x02a1, B:65:0x02c4, B:67:0x02c8), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x036d A[Catch: all -> 0x071c, TRY_ENTER, TryCatch #3 {all -> 0x071c, blocks: (B:13:0x0054, B:16:0x007b, B:19:0x00a7, B:22:0x00d3, B:25:0x0101, B:28:0x012f, B:31:0x0169, B:35:0x01ad, B:38:0x01f1, B:42:0x0221, B:45:0x023f, B:48:0x025d, B:90:0x039b, B:95:0x03a8, B:51:0x0270, B:88:0x0382, B:54:0x0281, B:78:0x031a, B:80:0x0322, B:81:0x0349, B:83:0x034f, B:86:0x036d, B:57:0x0291, B:75:0x02e7, B:60:0x0299, B:72:0x02d5, B:63:0x02a1, B:65:0x02c4, B:67:0x02c8), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0382 A[Catch: all -> 0x071c, PHI: r0 r6 r11 r12 r13 r14
      0x0382: PHI (r0v21 jc3) = (r0v13 jc3), (r0v23 jc3) binds: [B:87:0x0380, B:52:0x0273] A[DONT_GENERATE, DONT_INLINE]
      0x0382: PHI (r6v4 java.lang.Object) = (r6v3 java.lang.Object), (r6v8 java.lang.Object) binds: [B:87:0x0380, B:52:0x0273] A[DONT_GENERATE, DONT_INLINE]
      0x0382: PHI (r11v6 w2f) = (r11v2 w2f), (r11v8 w2f) binds: [B:87:0x0380, B:52:0x0273] A[DONT_GENERATE, DONT_INLINE]
      0x0382: PHI (r12v8 java.util.List) = (r12v4 java.util.List), (r12v9 java.util.List) binds: [B:87:0x0380, B:52:0x0273] A[DONT_GENERATE, DONT_INLINE]
      0x0382: PHI (r13v8 boolean) = (r13v4 boolean), (r13v9 boolean) binds: [B:87:0x0380, B:52:0x0273] A[DONT_GENERATE, DONT_INLINE]
      0x0382: PHI (r14v16 gof) = (r14v11 gof), (r14v17 gof) binds: [B:87:0x0380, B:52:0x0273] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x071c, blocks: (B:13:0x0054, B:16:0x007b, B:19:0x00a7, B:22:0x00d3, B:25:0x0101, B:28:0x012f, B:31:0x0169, B:35:0x01ad, B:38:0x01f1, B:42:0x0221, B:45:0x023f, B:48:0x025d, B:90:0x039b, B:95:0x03a8, B:51:0x0270, B:88:0x0382, B:54:0x0281, B:78:0x031a, B:80:0x0322, B:81:0x0349, B:83:0x034f, B:86:0x036d, B:57:0x0291, B:75:0x02e7, B:60:0x0299, B:72:0x02d5, B:63:0x02a1, B:65:0x02c4, B:67:0x02c8), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x039b A[Catch: all -> 0x071c, PHI: r0 r2 r6 r11 r12 r13 r14
      0x039b: PHI (r0v24 jc3) = (r0v21 jc3), (r0v26 jc3) binds: [B:89:0x0399, B:49:0x0260] A[DONT_GENERATE, DONT_INLINE]
      0x039b: PHI (r2v14 java.lang.Object) = (r2v12 java.lang.Object), (r2v20 java.lang.Object) binds: [B:89:0x0399, B:49:0x0260] A[DONT_GENERATE, DONT_INLINE]
      0x039b: PHI (r6v9 boolean) = (r6v6 boolean), (r6v12 boolean) binds: [B:89:0x0399, B:49:0x0260] A[DONT_GENERATE, DONT_INLINE]
      0x039b: PHI (r11v9 w2f) = (r11v6 w2f), (r11v11 w2f) binds: [B:89:0x0399, B:49:0x0260] A[DONT_GENERATE, DONT_INLINE]
      0x039b: PHI (r12v10 java.util.List) = (r12v8 java.util.List), (r12v11 java.util.List) binds: [B:89:0x0399, B:49:0x0260] A[DONT_GENERATE, DONT_INLINE]
      0x039b: PHI (r13v10 boolean) = (r13v8 boolean), (r13v11 boolean) binds: [B:89:0x0399, B:49:0x0260] A[DONT_GENERATE, DONT_INLINE]
      0x039b: PHI (r14v18 gof) = (r14v16 gof), (r14v19 gof) binds: [B:89:0x0399, B:49:0x0260] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x071c, blocks: (B:13:0x0054, B:16:0x007b, B:19:0x00a7, B:22:0x00d3, B:25:0x0101, B:28:0x012f, B:31:0x0169, B:35:0x01ad, B:38:0x01f1, B:42:0x0221, B:45:0x023f, B:48:0x025d, B:90:0x039b, B:95:0x03a8, B:51:0x0270, B:88:0x0382, B:54:0x0281, B:78:0x031a, B:80:0x0322, B:81:0x0349, B:83:0x034f, B:86:0x036d, B:57:0x0291, B:75:0x02e7, B:60:0x0299, B:72:0x02d5, B:63:0x02a1, B:65:0x02c4, B:67:0x02c8), top: B:211:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x03a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:99:0x03ca A[Catch: all -> 0x0719, TryCatch #2 {all -> 0x0719, blocks: (B:112:0x0436, B:114:0x0445, B:106:0x03f6, B:108:0x03fc, B:109:0x0401, B:97:0x03bf, B:99:0x03ca, B:101:0x03d0, B:103:0x03dc), top: B:215:0x03bf }] */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02e2, code lost:
    
        if (r14.a(r12) == r13) goto L74;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0322, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v40, types: [shf[]] */
    /* JADX WARN: Type inference failed for: r14v54, types: [shf[]] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12, types: [rof] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [rof] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [rof] */
    /* JADX WARN: Type inference failed for: r4v3, types: [vmg] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [vmg] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v29, types: [shf[]] */
    /* JADX WARN: Type inference failed for: r7v18, types: [shf[]] */
    /* JADX WARN: Type inference failed for: r7v25, types: [shf[]] */
    /* JADX WARN: Type inference failed for: r7v34, types: [shf[]] */
    @Override // defpackage.y01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(boolean r38, defpackage.la3 r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rof.d(boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0159 A[Catch: Exception -> 0x017d, CancellationException -> 0x018f, TryCatch #3 {CancellationException -> 0x018f, Exception -> 0x017d, blocks: (B:11:0x0028, B:58:0x011c, B:60:0x0124, B:70:0x013f, B:73:0x0145, B:75:0x0149, B:79:0x0152, B:81:0x015b, B:80:0x0159, B:69:0x0139, B:16:0x0036, B:18:0x0046, B:20:0x0050, B:22:0x0059, B:24:0x005f, B:26:0x007a, B:30:0x0087, B:32:0x00a2, B:34:0x00a8, B:36:0x00b2, B:38:0x00c6, B:42:0x00cf, B:54:0x010f, B:43:0x00d8, B:45:0x00e5, B:47:0x00f2, B:49:0x00fd, B:53:0x0106), top: B:91:0x0024 }] */
    @Override // defpackage.y01
    public final Object g(g82 g82Var, la3 la3Var) {
        pof pofVar;
        g6f g6fVar;
        Object acdVar;
        String strX1;
        if (la3Var instanceof pof) {
            pofVar = (pof) la3Var;
            int i = pofVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                pofVar.x = i - Integer.MIN_VALUE;
            } else {
                pofVar = new pof(this, la3Var);
            }
        } else {
            pofVar = new pof(this, la3Var);
        }
        Object objB = pofVar.v;
        int i2 = pofVar.x;
        try {
            if (i2 == 0) {
                d26.N(objB);
                Long lJ0 = edg.J0(g82Var.a());
                Integer numG = g82Var.g();
                a6f a6fVar = new a6f(lJ0, numG != null ? String.valueOf(numG.intValue()) : null);
                if (a6fVar.a() == null && a6fVar.b() == null) {
                    return new a72(new IllegalArgumentException("No usable id for " + g82Var.a()));
                }
                int iOrdinal = g82Var.c().ordinal();
                if (iOrdinal == 0) {
                    d6f d6fVar = new d6f(a6fVar);
                    String strD = g82Var.d();
                    g6fVar = new g6f(d6fVar, null, null, (strD == null || xcg.X0(strD)) ? null : strD, 14);
                } else {
                    if (iOrdinal != 3) {
                        return new a72(new IllegalArgumentException("Unsupported Simkl check-in mediaType=" + g82Var.c()));
                    }
                    Integer numF = g82Var.f();
                    if (numF == null) {
                        return new a72(new IllegalArgumentException("Episode check-in requires seasonNumber"));
                    }
                    int iIntValue = numF.intValue();
                    Integer numB = g82Var.b();
                    if (numB == null) {
                        return new a72(new IllegalArgumentException("Episode check-in requires episodeNumber"));
                    }
                    int iIntValue2 = numB.intValue();
                    d6f d6fVar2 = new d6f(a6fVar);
                    x5f x5fVar = new x5f(iIntValue, iIntValue2);
                    String strD2 = g82Var.d();
                    g6fVar = new g6f(null, d6fVar2, x5fVar, (strD2 == null || xcg.X0(strD2)) ? null : strD2, 9);
                }
                vof vofVar = this.b;
                pofVar.x = 1;
                objB = vofVar.b(g6fVar, pofVar);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objB);
            }
            pbd pbdVar = (pbd) objB;
            if (pbdVar.a()) {
                return new b72(7, null, null, null);
            }
            try {
                v1 v1Var = pbdVar.e;
                acdVar = v1Var != null ? v1Var.a() : null;
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            String str = (String) acdVar;
            if (str == null) {
                strX1 = pbdVar.b;
            } else {
                String str2 = xcg.X0(str) ? null : str;
                if (str2 != null) {
                    strX1 = xcg.x1(200, str2);
                } else {
                    strX1 = pbdVar.b;
                }
            }
            return new a72(new RuntimeException("Simkl check-in HTTP " + pbdVar.a + ": " + strX1));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.o.a, "Simkl checkIn threw", e2);
            return new a72(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r6 == r4) goto L22;
     */
    @Override // defpackage.y01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.la3 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.fof
            if (r0 == 0) goto L13
            r0 = r6
            fof r0 = (defpackage.fof) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            fof r0 = new fof
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.d26.N(r6)
            goto L60
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L31:
            defpackage.d26.N(r6)
            goto L44
        L35:
            defpackage.d26.N(r6)
            rpf r6 = r5.i
            rg5 r6 = r6.n
            r0.x = r3
            java.lang.Object r6 = defpackage.bf3.v(r6, r0)
            if (r6 == r4) goto L5f
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L68
            wv0 r6 = defpackage.wv0.v
            zsg r5 = r5.h
            r5.getClass()
            jog r5 = r5.H(r6)
            r0.x = r2
            java.lang.Object r6 = defpackage.bf3.v(r5, r0)
            if (r6 != r4) goto L60
        L5f:
            return r4
        L60:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 == 0) goto L69
        L68:
            r3 = 0
        L69:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rof.h(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    @Override // defpackage.y01
    public final Object i(cag cagVar, la3 la3Var) {
        qof qofVar;
        imf imfVar;
        int i;
        if (la3Var instanceof qof) {
            qofVar = (qof) la3Var;
            int i2 = qofVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qofVar.x = i2 - Integer.MIN_VALUE;
            } else {
                qofVar = new qof(this, la3Var);
            }
        } else {
            qofVar = new qof(this, la3Var);
        }
        qof qofVar2 = qofVar;
        Object objE = qofVar2.v;
        int i3 = qofVar2.x;
        try {
            if (i3 == 0) {
                d26.N(objE);
                Long lJ0 = edg.J0(cagVar.a());
                Integer numE = cagVar.e();
                a6f a6fVar = new a6f(lJ0, numE != null ? String.valueOf(numE.intValue()) : null);
                if (a6fVar.a() == null && a6fVar.b() == null) {
                    return new acd(new IllegalArgumentException("No usable id for " + cagVar.a()));
                }
                int iOrdinal = cagVar.c().ordinal();
                if (iOrdinal == 0) {
                    imfVar = new imf(new d6f(a6fVar), (d6f) null, (x5f) null, 0.0d, 6);
                } else {
                    if (iOrdinal != 3) {
                        return new acd(new IllegalArgumentException("Unsupported Simkl stop mediaType=" + cagVar.c()));
                    }
                    Integer numD = cagVar.d();
                    if (numD == null) {
                        return new acd(new IllegalArgumentException("Episode stop requires seasonNumber"));
                    }
                    int iIntValue = numD.intValue();
                    Integer numB = cagVar.b();
                    if (numB == null) {
                        return new acd(new IllegalArgumentException("Episode stop requires episodeNumber"));
                    }
                    imfVar = new imf((d6f) null, new d6f(a6fVar), new x5f(iIntValue, numB.intValue()), 0.0d, 1);
                }
                vof vofVar = this.b;
                qofVar2.x = 1;
                bm2 bm2Var = vofVar.a;
                objE = bm2Var.e(qo6.c, "scrobble/stop", new njc(imfVar, (byte) 29), new dff(bm2Var, (byte) 22), qofVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (pbdVar.a() || (i = pbdVar.a) == 409) {
                return woi.a;
            }
            return new acd(new RuntimeException("Simkl scrobbleStop HTTP " + i));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.o.a, "Simkl scrobbleStop threw", e2);
            return new acd(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0084 A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:19:0x0043, B:31:0x007c, B:33:0x0084, B:34:0x0098, B:29:0x0069), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0098 A[Catch: all -> 0x0102, TRY_LEAVE, TryCatch #1 {all -> 0x0102, blocks: (B:19:0x0043, B:31:0x007c, B:33:0x0084, B:34:0x0098, B:29:0x0069), top: B:74:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:14:0x0035, B:38:0x00ad, B:39:0x00b1, B:41:0x00cd, B:44:0x00d5, B:47:0x00da), top: B:72:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.Object, rof, vmg] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [j1d] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [j1d] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [j1d] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    @Override // defpackage.y01
    public final Object j(la3 la3Var) throws Throwable {
        hof hofVar;
        ?? r2;
        j1d j1dVar;
        ijf ijfVar;
        Object objU;
        ijf ijfVar2;
        ?? r3;
        v68 v68Var;
        dtg dtgVar;
        if (la3Var instanceof hof) {
            hofVar = (hof) la3Var;
            int i = hofVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                hofVar.z = i - Integer.MIN_VALUE;
            } else {
                hofVar = new hof(this, la3Var);
            }
        } else {
            hofVar = new hof(this, la3Var);
        }
        Object objH = hofVar.x;
        ?? r4 = hofVar.z;
        atg atgVar = atg.a;
        n5g n5gVar = this.a;
        boolean z = true;
        jc3 jc3Var = jc3.q;
        try {
            if (r4 == 0) {
                d26.N(objH);
                hofVar.z = 1;
                objH = h(hofVar);
                if (objH != jc3Var) {
                }
                return jc3Var;
            }
            if (r4 != 1) {
                if (r4 != 2) {
                    if (r4 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ijfVar2 = hofVar.w;
                    r2 = hofVar.v;
                    try {
                        d26.N(objH);
                        r3 = r2;
                        v68Var = (v68) objH;
                        ijfVar = ijfVar2;
                        r2 = r3;
                        int iE = ijfVar.e();
                        int i2 = v68Var.a;
                        int i3 = v68Var.b;
                        int i4 = iE + i2;
                        int iB = ijfVar.b() + i3;
                        int iA = ijfVar.a();
                        if (ijfVar.b() <= 0 && !ijfVar.d() && i3 <= 0 && !v68Var.c) {
                            z = false;
                        }
                        elc elcVar = new elc(z, i4, iB, iA, ijfVar.c());
                        if (r2.q) {
                            dtgVar = (dtg) n5gVar.getValue();
                            if ((dtgVar instanceof atg) || ((dtgVar instanceof ctg) && ((ctg) dtgVar).a == cng.v)) {
                                l(atgVar);
                            }
                        }
                        return elcVar;
                    } catch (Throwable th) {
                        th = th;
                        if (r2.q) {
                            dtg dtgVar2 = (dtg) n5gVar.getValue();
                            if ((dtgVar2 instanceof atg) || ((dtgVar2 instanceof ctg) && ((ctg) dtgVar2).a == cng.v)) {
                                l(atgVar);
                            }
                        }
                        throw th;
                    }
                }
                j1dVar = hofVar.v;
                d26.N(objH);
                ijfVar = (ijf) objH;
                if (!ijfVar.d()) {
                    qef qefVar = this.l;
                    hofVar.v = j1dVar;
                    hofVar.w = ijfVar;
                    hofVar.z = 3;
                    objU = qefVar.u(hofVar);
                    if (objU != jc3Var) {
                        j1d j1dVar2 = j1dVar;
                        ijfVar2 = ijfVar;
                        objH = objU;
                        r3 = j1dVar2;
                        v68Var = (v68) objH;
                        ijfVar = ijfVar2;
                        r2 = r3;
                    }
                    return jc3Var;
                }
                v68Var = new v68(0, 0, false, 0L, 0, 0, null, 124);
                r2 = j1dVar;
                int iE2 = ijfVar.e();
                int i5 = v68Var.a;
                int i6 = v68Var.b;
                int i7 = iE2 + i5;
                int iB2 = ijfVar.b() + i6;
                int iA2 = ijfVar.a();
                if (ijfVar.b() <= 0) {
                    z = false;
                }
                elc elcVar2 = new elc(z, i7, iB2, iA2, ijfVar.c());
                if (r2.q) {
                    dtgVar = (dtg) n5gVar.getValue();
                    if (dtgVar instanceof atg) {
                        l(atgVar);
                    } else {
                        l(atgVar);
                    }
                }
                return elcVar2;
            }
            d26.N(objH);
            if (!((Boolean) objH).booleanValue()) {
                return new elc();
            }
            j1dVar = new j1d();
            jkf jkfVar = this.d;
            ghe gheVar = new ghe((Object) j1dVar, (Object) this, (byte) 11);
            hofVar.v = j1dVar;
            hofVar.z = 2;
            objH = jkfVar.d(gheVar, hofVar);
            if (objH != jc3Var) {
                ijfVar = (ijf) objH;
                if (!ijfVar.d()) {
                    v68Var = new v68(0, 0, false, 0L, 0, 0, null, 124);
                    r2 = j1dVar;
                } else {
                    qef qefVar2 = this.l;
                    hofVar.v = j1dVar;
                    hofVar.w = ijfVar;
                    hofVar.z = 3;
                    objU = qefVar2.u(hofVar);
                    if (objU != jc3Var) {
                        j1d j1dVar3 = j1dVar;
                        ijfVar2 = ijfVar;
                        objH = objU;
                        r3 = j1dVar3;
                        v68Var = (v68) objH;
                        ijfVar = ijfVar2;
                        r2 = r3;
                    }
                }
                int iE3 = ijfVar.e();
                int i8 = v68Var.a;
                int i9 = v68Var.b;
                int i10 = iE3 + i8;
                int iB3 = ijfVar.b() + i9;
                int iA3 = ijfVar.a();
                if (ijfVar.b() <= 0) {
                    z = false;
                }
                elc elcVar3 = new elc(z, i10, iB3, iA3, ijfVar.c());
                if (r2.q) {
                    dtgVar = (dtg) n5gVar.getValue();
                    if (dtgVar instanceof atg) {
                        l(atgVar);
                    } else {
                        l(atgVar);
                    }
                }
                return elcVar3;
            }
            return jc3Var;
        } catch (Throwable th2) {
            th = th2;
            r2 = r4;
        }
    }

    @Override // defpackage.vmg
    public final Object p(umg umgVar) {
        Object objO = o(this.n, umgVar);
        return objO == jc3.q ? objO : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.vmg
    public final Object r(ja3 ja3Var) {
        iof iofVar;
        if (ja3Var instanceof iof) {
            iofVar = (iof) ja3Var;
            int i = iofVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                iofVar.x = i - Integer.MIN_VALUE;
            } else {
                iofVar = new iof(this, (la3) ja3Var);
            }
        } else {
            iofVar = new iof(this, (la3) ja3Var);
        }
        Object objJ = iofVar.v;
        int i2 = iofVar.x;
        if (i2 == 0) {
            d26.N(objJ);
            dof dofVar = new dof(this, (byte) 1);
            iofVar.x = 1;
            objJ = this.e.j(dofVar, iofVar);
            jc3 jc3Var = jc3.q;
            if (objJ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objJ);
        }
        jff jffVar = (jff) objJ;
        return new smg(jffVar.b(), jffVar.c(), jffVar.a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.vmg
    public final Object s(ja3 ja3Var) {
        jof jofVar;
        if (ja3Var instanceof jof) {
            jofVar = (jof) ja3Var;
            int i = jofVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jofVar.x = i - Integer.MIN_VALUE;
            } else {
                jofVar = new jof(this, (la3) ja3Var);
            }
        } else {
            jofVar = new jof(this, (la3) ja3Var);
        }
        Object objM = jofVar.v;
        int i2 = jofVar.x;
        if (i2 == 0) {
            d26.N(objM);
            dof dofVar = new dof(this, (byte) 0);
            jofVar.x = 1;
            objM = this.e.m(dofVar, jofVar);
            jc3 jc3Var = jc3.q;
            if (objM == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM);
        }
        jff jffVar = (jff) objM;
        return new smg(jffVar.b(), jffVar.c(), jffVar.a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.vmg
    public final Object t(ja3 ja3Var) {
        kof kofVar;
        if (ja3Var instanceof kof) {
            kofVar = (kof) ja3Var;
            int i = kofVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kofVar.x = i - Integer.MIN_VALUE;
            } else {
                kofVar = new kof(this, (la3) ja3Var);
            }
        } else {
            kofVar = new kof(this, (la3) ja3Var);
        }
        Object obj = kofVar.v;
        int i2 = kofVar.x;
        if (i2 == 0) {
            d26.N(obj);
            kofVar.x = 1;
            lpf lpfVar = this.f;
            lpfVar.getClass();
            Object objQ = bv3.q(kofVar, new kpf(lpfVar, null));
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0095  */
    /* JADX WARN: Code duplicated, block: B:23:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:30:0x010e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0119  */
    /* JADX WARN: Code duplicated, block: B:35:0x013b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0117 -> B:36:0x0144). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0138 -> B:36:0x0144). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x013b -> B:36:0x0144). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object u(defpackage.phf r25, boolean r26, boolean r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rof.u(phf, boolean, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object v(List list, boolean z, emf emfVar, la3 la3Var) {
        mof mofVar;
        m1d m1dVar;
        jc3 jc3Var;
        boolean z2;
        m1d m1dVar2;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        LinkedHashSet linkedHashSet3;
        LinkedHashSet linkedHashSet4;
        LinkedHashSet linkedHashSet5;
        m1d m1dVar3;
        m1d m1dVar4;
        if (la3Var instanceof mof) {
            mofVar = (mof) la3Var;
            int i = mofVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                mofVar.F = i - Integer.MIN_VALUE;
            } else {
                mofVar = new mof(this, la3Var);
            }
        } else {
            mofVar = new mof(this, la3Var);
        }
        mof mofVar2 = mofVar;
        Object obj = mofVar2.D;
        int i2 = mofVar2.F;
        jc3 jc3Var2 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                z2 = mofVar2.C;
                LinkedHashSet linkedHashSet6 = mofVar2.B;
                linkedHashSet4 = mofVar2.A;
                LinkedHashSet linkedHashSet7 = mofVar2.z;
                LinkedHashSet linkedHashSet8 = mofVar2.y;
                LinkedHashSet linkedHashSet9 = mofVar2.x;
                m1dVar = mofVar2.w;
                m1dVar2 = mofVar2.v;
                d26.N(obj);
                linkedHashSet5 = linkedHashSet6;
                linkedHashSet3 = linkedHashSet7;
                jc3Var = jc3Var2;
                linkedHashSet2 = linkedHashSet8;
                linkedHashSet = linkedHashSet9;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m1dVar3 = mofVar2.w;
                m1dVar4 = mofVar2.v;
                d26.N(obj);
            }
            m1dVar = m1dVar3;
            m1dVar2 = m1dVar4;
            return new eof(m1dVar2.q, m1dVar.q, 0);
        }
        d26.N(obj);
        m1d m1dVar5 = new m1d();
        m1dVar = new m1d();
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        LinkedHashSet linkedHashSet11 = new LinkedHashSet();
        LinkedHashSet linkedHashSet12 = new LinkedHashSet();
        LinkedHashSet linkedHashSet13 = new LinkedHashSet();
        LinkedHashSet linkedHashSet14 = new LinkedHashSet();
        if (list.isEmpty()) {
            return new eof(0, 0, 0);
        }
        jc3Var = jc3Var2;
        nof nofVar = new nof(list, this, emfVar, z, m1dVar5, linkedHashSet10, linkedHashSet11, linkedHashSet12, linkedHashSet13, linkedHashSet14, m1dVar, null);
        mofVar2.v = m1dVar5;
        mofVar2.w = m1dVar;
        mofVar2.x = linkedHashSet10;
        mofVar2.y = linkedHashSet11;
        mofVar2.z = linkedHashSet12;
        mofVar2.A = linkedHashSet13;
        mofVar2.B = linkedHashSet14;
        mofVar2.C = z;
        mofVar2.F = 1;
        if (bv3.q(mofVar2, nofVar) != jc3Var) {
            z2 = z;
            m1dVar2 = m1dVar5;
            linkedHashSet = linkedHashSet10;
            linkedHashSet2 = linkedHashSet11;
            linkedHashSet3 = linkedHashSet12;
            linkedHashSet4 = linkedHashSet13;
            linkedHashSet5 = linkedHashSet14;
        }
        return jc3Var;
        if (m1dVar.q == 0 && z2) {
            uhf uhfVar = new uhf(linkedHashSet, linkedHashSet2, linkedHashSet3, linkedHashSet4, linkedHashSet5);
            mofVar2.v = m1dVar2;
            mofVar2.w = m1dVar;
            mofVar2.x = null;
            mofVar2.y = null;
            mofVar2.z = null;
            mofVar2.A = null;
            mofVar2.B = null;
            mofVar2.C = z2;
            mofVar2.F = 2;
            if (this.c.v(uhfVar, mofVar2) != jc3Var) {
                m1dVar3 = m1dVar;
                m1dVar4 = m1dVar2;
                m1dVar = m1dVar3;
                m1dVar2 = m1dVar4;
            }
            return jc3Var;
        }
        return new eof(m1dVar2.q, m1dVar.q, 0);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object w(qhf qhfVar, boolean z, la3 la3Var) {
        oof oofVar;
        qhf qhfVar2;
        qhf qhfVar3;
        Iterator it;
        shf shfVar;
        String strB;
        String strC;
        boolean z2 = z;
        if (la3Var instanceof oof) {
            oofVar = (oof) la3Var;
            int i = oofVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                oofVar.A = i - Integer.MIN_VALUE;
            } else {
                oofVar = new oof(this, la3Var);
            }
        } else {
            oofVar = new oof(this, la3Var);
        }
        Object objP = oofVar.y;
        int i2 = oofVar.A;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objP);
            l(new ctg(cng.x, (nlg) null, (String) null, 1, 1, (String) null, 102));
            String strP = s6e.P(qhfVar.a());
            if (strP == null) {
                strP = qhfVar.a();
            }
            emf emfVarC = qhfVar.c();
            oofVar.v = qhfVar;
            oofVar.x = z2;
            oofVar.A = 1;
            objP = this.c.p(strP, z2, emfVarC, oofVar);
            if (objP != jc3Var) {
                qhfVar2 = qhfVar;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            z2 = oofVar.x;
            qhfVar2 = oofVar.v;
            d26.N(objP);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = oofVar.x;
            it = oofVar.w;
            qhfVar3 = oofVar.v;
            d26.N(objP);
        }
        while (it.hasNext()) {
            shfVar = (shf) it.next();
            strB = shfVar.b();
            if (strB != null) {
                strC = shfVar.c();
                oofVar.v = qhfVar3;
                oofVar.w = it;
                oofVar.x = z2;
                oofVar.A = 2;
                if (this.g.d(strC, strB, oofVar) == jc3Var) {
                    return jc3Var;
                }
            }
        }
        return new eof(((ArrayList) qhfVar3.b()).size(), 0, qhfVar3.d());
        if (!((bif) objP).a()) {
            return new eof(0, ((ArrayList) qhfVar2.b()).size(), qhfVar2.d());
        }
        qhfVar3 = qhfVar2;
        it = ((ArrayList) qhfVar2.b()).iterator();
        while (it.hasNext()) {
            shfVar = (shf) it.next();
            strB = shfVar.b();
            if (strB != null) {
                strC = shfVar.c();
                oofVar.v = qhfVar3;
                oofVar.w = it;
                oofVar.x = z2;
                oofVar.A = 2;
                if (this.g.d(strC, strB, oofVar) == jc3Var) {
                    return jc3Var;
                }
            }
        }
        return new eof(((ArrayList) qhfVar3.b()).size(), 0, qhfVar3.d());
    }
}
