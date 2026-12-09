package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class bzc {
    public static final /* synthetic */ int f = 0;
    public final yyc a;
    public final da3 b;
    public final pe8 c;
    public final qy2 d;
    public volatile /* synthetic */ int e;

    static {
        AtomicIntegerFieldUpdater.newUpdater(bzc.class, "e");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0093  */
    /* JADX WARN: Code duplicated, block: B:18:0x009d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0124  */
    /* JADX WARN: Code duplicated, block: B:24:0x013d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0149  */
    /* JADX WARN: Code duplicated, block: B:29:0x0153  */
    /* JADX WARN: Code duplicated, block: B:31:0x015f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0168  */
    /* JADX WARN: Code duplicated, block: B:37:0x0183  */
    public bzc(yyc yycVar) {
        Object dx6Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        iv6 iv6Var;
        Object obj;
        q8e q8eVar;
        int i;
        Object obj2;
        Object obj3;
        Object obj4;
        this.a = yycVar;
        byte b = 3;
        this.b = bv3.a(i53.G(jn4.q(), new ic3(ya6.w, b)));
        vx vxVar = new vx();
        vxVar.b = new WeakReference(this);
        vxVar.c = new tx(vxVar, this);
        byte b2 = 0;
        vxVar.d = new ux(vxVar, b2);
        pe8 pe8Var = new pe8();
        pe8Var.q = this;
        int i2 = Build.VERSION.SDK_INT;
        byte b3 = 1;
        if (i2 >= 26) {
            if (!p76.a) {
                dx6Var = (i2 == 26 || i2 == 27) ? new er4((byte) 20) : new dx6(true);
            }
            pe8Var.t = dx6Var;
            this.c = pe8Var;
            qy2 qy2Var = yycVar.f;
            qy2Var.getClass();
            bm2 bm2Var = new bm2(qy2Var);
            ArrayList arrayList3 = (ArrayList) bm2Var.v;
            arrayList = (ArrayList) bm2Var.w;
            ArrayList arrayList4 = (ArrayList) bm2Var.u;
            arrayList2 = (ArrayList) bm2Var.x;
            iv6Var = yycVar.b;
            obj = iv6Var.e.a.get(bv6.a);
            if (((Boolean) (obj == null ? Boolean.TRUE : obj)).booleanValue()) {
                arrayList.add(new n9a((byte) 16));
                arrayList2.add(new n9a((byte) 17));
            }
            bm2Var.a(new az(b2), r1d.a(Uri.class));
            bm2Var.a(new az(b), r1d.a(Integer.class));
            arrayList4.add(new k3b(new dx((byte) 0), r1d.a(ksi.class)));
            bm2Var.b(new jh0(b2), r1d.a(ksi.class));
            bm2Var.b(new jh0((byte) 4), r1d.a(ksi.class));
            bm2Var.b(new jh0((byte) 9), r1d.a(ksi.class));
            bm2Var.b(new jh0((byte) 6), r1d.a(Drawable.class));
            w25 w25Var = cv6.a;
            Object obj5 = iv6Var.e.a.get(cv6.a);
            int iIntValue = ((Number) (obj5 == null ? 4 : obj5)).intValue();
            int i3 = r8e.a;
            q8eVar = new q8e(iIntValue);
            i = Build.VERSION.SDK_INT;
            obj2 = v05.a;
            if (i >= 29) {
                obj3 = iv6Var.e.a.get(cv6.c);
                if (((Boolean) (obj3 == null ? Boolean.TRUE : obj3)).booleanValue()) {
                    obj4 = iv6Var.e.a.get(cv6.b);
                    if (((v05) (obj4 == null ? obj2 : obj4)).equals(obj2)) {
                        arrayList2.add(new py2(new n6g(q8eVar), b2));
                    }
                }
            }
            Object obj6 = iv6Var.e.a.get(cv6.b);
            arrayList2.add(new py2(new pi1(q8eVar, (v05) (obj6 != null ? obj6 : obj2)), b2));
            bm2Var.a(new az(b3), r1d.a(File.class));
            bm2Var.b(new jh0((byte) 8), r1d.a(ksi.class));
            bm2Var.b(new jh0((byte) 3), r1d.a(ByteBuffer.class));
            bm2Var.a(new az((byte) 4), r1d.a(String.class));
            byte b4 = 2;
            bm2Var.a(new az(b4), r1d.a(p6b.class));
            arrayList4.add(new k3b(new dx((byte) 1), r1d.a(ksi.class)));
            arrayList4.add(new k3b(new dx((byte) 2), r1d.a(ksi.class)));
            bm2Var.b(new jh0((byte) 7), r1d.a(ksi.class));
            bm2Var.b(new jh0(b4), r1d.a(byte[].class));
            bm2Var.b(new jh0((byte) 5), r1d.a(ksi.class));
            bm2Var.b(new jh0(b3), r1d.a(Bitmap.class));
            arrayList3.add(new br4(this, vxVar, pe8Var));
            this.d = new qy2(i53.P(arrayList3), i53.P((ArrayList) bm2Var.t), i53.P(arrayList4), i53.P(arrayList), i53.P(arrayList2));
        }
        boolean z = p76.a;
        dx6Var = new dx6(false);
        pe8Var.t = dx6Var;
        this.c = pe8Var;
        qy2 qy2Var2 = yycVar.f;
        qy2Var2.getClass();
        bm2 bm2Var2 = new bm2(qy2Var2);
        ArrayList arrayList5 = (ArrayList) bm2Var2.v;
        arrayList = (ArrayList) bm2Var2.w;
        ArrayList arrayList6 = (ArrayList) bm2Var2.u;
        arrayList2 = (ArrayList) bm2Var2.x;
        iv6Var = yycVar.b;
        obj = iv6Var.e.a.get(bv6.a);
        if (((Boolean) (obj == null ? Boolean.TRUE : obj)).booleanValue()) {
            arrayList.add(new n9a((byte) 16));
            arrayList2.add(new n9a((byte) 17));
        }
        bm2Var2.a(new az(b2), r1d.a(Uri.class));
        bm2Var2.a(new az(b), r1d.a(Integer.class));
        arrayList6.add(new k3b(new dx((byte) 0), r1d.a(ksi.class)));
        bm2Var2.b(new jh0(b2), r1d.a(ksi.class));
        bm2Var2.b(new jh0((byte) 4), r1d.a(ksi.class));
        bm2Var2.b(new jh0((byte) 9), r1d.a(ksi.class));
        bm2Var2.b(new jh0((byte) 6), r1d.a(Drawable.class));
        w25 w25Var2 = cv6.a;
        Object obj7 = iv6Var.e.a.get(cv6.a);
        int iIntValue2 = ((Number) (obj7 == null ? 4 : obj7)).intValue();
        int i4 = r8e.a;
        q8eVar = new q8e(iIntValue2);
        i = Build.VERSION.SDK_INT;
        obj2 = v05.a;
        if (i >= 29) {
            obj3 = iv6Var.e.a.get(cv6.c);
            if (((Boolean) (obj3 == null ? Boolean.TRUE : obj3)).booleanValue()) {
                obj4 = iv6Var.e.a.get(cv6.b);
                if (((v05) (obj4 == null ? obj2 : obj4)).equals(obj2)) {
                    arrayList2.add(new py2(new n6g(q8eVar), b2));
                }
            }
        }
        Object obj8 = iv6Var.e.a.get(cv6.b);
        arrayList2.add(new py2(new pi1(q8eVar, (v05) (obj8 != null ? obj8 : obj2)), b2));
        bm2Var2.a(new az(b3), r1d.a(File.class));
        bm2Var2.b(new jh0((byte) 8), r1d.a(ksi.class));
        bm2Var2.b(new jh0((byte) 3), r1d.a(ByteBuffer.class));
        bm2Var2.a(new az((byte) 4), r1d.a(String.class));
        byte b5 = 2;
        bm2Var2.a(new az(b5), r1d.a(p6b.class));
        arrayList6.add(new k3b(new dx((byte) 1), r1d.a(ksi.class)));
        arrayList6.add(new k3b(new dx((byte) 2), r1d.a(ksi.class)));
        bm2Var2.b(new jh0((byte) 7), r1d.a(ksi.class));
        bm2Var2.b(new jh0(b5), r1d.a(byte[].class));
        bm2Var2.b(new jh0((byte) 5), r1d.a(ksi.class));
        bm2Var2.b(new jh0(b3), r1d.a(Bitmap.class));
        arrayList5.add(new br4(this, vxVar, pe8Var));
        this.d = new qy2(i53.P(arrayList5), i53.P((ArrayList) bm2Var2.t), i53.P(arrayList6), i53.P(arrayList), i53.P(arrayList2));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017b  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01bf A[Catch: all -> 0x028a, TryCatch #4 {all -> 0x028a, blocks: (B:15:0x003a, B:145:0x0241, B:147:0x0247, B:149:0x0252, B:151:0x0262, B:152:0x0268, B:153:0x026c, B:155:0x0270, B:158:0x027c, B:159:0x0281, B:26:0x0067, B:112:0x01a5, B:114:0x01a9, B:116:0x01af, B:118:0x01b5, B:120:0x01b9, B:123:0x01bf, B:125:0x01c7, B:127:0x01d1, B:130:0x01db, B:132:0x01e9, B:135:0x01f0, B:136:0x01f8), top: B:187:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d1 A[Catch: all -> 0x028a, TryCatch #4 {all -> 0x028a, blocks: (B:15:0x003a, B:145:0x0241, B:147:0x0247, B:149:0x0252, B:151:0x0262, B:152:0x0268, B:153:0x026c, B:155:0x0270, B:158:0x027c, B:159:0x0281, B:26:0x0067, B:112:0x01a5, B:114:0x01a9, B:116:0x01af, B:118:0x01b5, B:120:0x01b9, B:123:0x01bf, B:125:0x01c7, B:127:0x01d1, B:130:0x01db, B:132:0x01e9, B:135:0x01f0, B:136:0x01f8), top: B:187:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:138:0x020f  */
    /* JADX WARN: Code duplicated, block: B:144:0x023d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0247 A[Catch: all -> 0x028a, TryCatch #4 {all -> 0x028a, blocks: (B:15:0x003a, B:145:0x0241, B:147:0x0247, B:149:0x0252, B:151:0x0262, B:152:0x0268, B:153:0x026c, B:155:0x0270, B:158:0x027c, B:159:0x0281, B:26:0x0067, B:112:0x01a5, B:114:0x01a9, B:116:0x01af, B:118:0x01b5, B:120:0x01b9, B:123:0x01bf, B:125:0x01c7, B:127:0x01d1, B:130:0x01db, B:132:0x01e9, B:135:0x01f0, B:136:0x01f8), top: B:187:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0252 A[Catch: all -> 0x028a, TryCatch #4 {all -> 0x028a, blocks: (B:15:0x003a, B:145:0x0241, B:147:0x0247, B:149:0x0252, B:151:0x0262, B:152:0x0268, B:153:0x026c, B:155:0x0270, B:158:0x027c, B:159:0x0281, B:26:0x0067, B:112:0x01a5, B:114:0x01a9, B:116:0x01af, B:118:0x01b5, B:120:0x01b9, B:123:0x01bf, B:125:0x01c7, B:127:0x01d1, B:130:0x01db, B:132:0x01e9, B:135:0x01f0, B:136:0x01f8), top: B:187:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0262 A[Catch: all -> 0x028a, TryCatch #4 {all -> 0x028a, blocks: (B:15:0x003a, B:145:0x0241, B:147:0x0247, B:149:0x0252, B:151:0x0262, B:152:0x0268, B:153:0x026c, B:155:0x0270, B:158:0x027c, B:159:0x0281, B:26:0x0067, B:112:0x01a5, B:114:0x01a9, B:116:0x01af, B:118:0x01b5, B:120:0x01b9, B:123:0x01bf, B:125:0x01c7, B:127:0x01d1, B:130:0x01db, B:132:0x01e9, B:135:0x01f0, B:136:0x01f8), top: B:187:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:153:0x026c A[Catch: all -> 0x028a, TryCatch #4 {all -> 0x028a, blocks: (B:15:0x003a, B:145:0x0241, B:147:0x0247, B:149:0x0252, B:151:0x0262, B:152:0x0268, B:153:0x026c, B:155:0x0270, B:158:0x027c, B:159:0x0281, B:26:0x0067, B:112:0x01a5, B:114:0x01a9, B:116:0x01af, B:118:0x01b5, B:120:0x01b9, B:123:0x01bf, B:125:0x01c7, B:127:0x01d1, B:130:0x01db, B:132:0x01e9, B:135:0x01f0, B:136:0x01f8), top: B:187:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0270 A[Catch: all -> 0x028a, TRY_LEAVE, TryCatch #4 {all -> 0x028a, blocks: (B:15:0x003a, B:145:0x0241, B:147:0x0247, B:149:0x0252, B:151:0x0262, B:152:0x0268, B:153:0x026c, B:155:0x0270, B:158:0x027c, B:159:0x0281, B:26:0x0067, B:112:0x01a5, B:114:0x01a9, B:116:0x01af, B:118:0x01b5, B:120:0x01b9, B:123:0x01bf, B:125:0x01c7, B:127:0x01d1, B:130:0x01db, B:132:0x01e9, B:135:0x01f0, B:136:0x01f8), top: B:187:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:158:0x027c A[Catch: all -> 0x028a, TRY_ENTER, TryCatch #4 {all -> 0x028a, blocks: (B:15:0x003a, B:145:0x0241, B:147:0x0247, B:149:0x0252, B:151:0x0262, B:152:0x0268, B:153:0x026c, B:155:0x0270, B:158:0x027c, B:159:0x0281, B:26:0x0067, B:112:0x01a5, B:114:0x01a9, B:116:0x01af, B:118:0x01b5, B:120:0x01b9, B:123:0x01bf, B:125:0x01c7, B:127:0x01d1, B:130:0x01db, B:132:0x01e9, B:135:0x01f0, B:136:0x01f8), top: B:187:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0298 A[Catch: all -> 0x02ac, TRY_LEAVE, TryCatch #5 {all -> 0x02ac, blocks: (B:170:0x0294, B:172:0x0298, B:175:0x02a5, B:176:0x02ab), top: B:188:0x0294 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x02a5 A[Catch: all -> 0x02ac, TRY_ENTER, TryCatch #5 {all -> 0x02ac, blocks: (B:170:0x0294, B:172:0x0298, B:175:0x02a5, B:176:0x02ab), top: B:188:0x0294 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a2, code lost:
    
        if (r1.d(r9) != r14) goto L111;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r17v0, types: [bzc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.lang.Object, kv6] */
    /* JADX WARN: Type inference failed for: r3v15, types: [pp6] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object, pp6] */
    /* JADX WARN: Type inference failed for: r3v18, types: [kv6] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object, pp6] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, pp6] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13, types: [kv6] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object, pp6] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [kv6] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, kv6] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v9, types: [kv6] */
    /* JADX WARN: Type inference failed for: r5v0, types: [kv6] */
    /* JADX WARN: Type inference failed for: r5v1, types: [gad] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.kv6 r18, int r19, defpackage.ja3 r20) {
        /*
            Method dump skipped, instruction units count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bzc.a(kv6, int, ja3):java.lang.Object");
    }

    public final Object b(kv6 kv6Var, ja3 ja3Var) {
        if (!(kv6Var.c instanceof l0j) && !(kv6Var.m instanceof j0j) && ((ss7) leg.p0(kv6Var, ov6.e)) == null) {
            return a(kv6Var, 1, ja3Var);
        }
        return bv3.q(ja3Var, new oza((byte) 17, (ja3) null, (Object) this, (Object) kv6Var));
    }

    public final fzc c() {
        return (fzc) this.a.d.getValue();
    }

    public final void d(by4 by4Var, pe8 pe8Var, pp6 pp6Var) {
        kv6 kv6VarB = by4Var.b();
        if (pe8Var instanceof sgi) {
            pgi pgiVarA = ((kgi) leg.p0(by4Var.b(), ov6.a)).a(by4Var);
            if (!(pgiVarA instanceof wca)) {
                pp6Var.getClass();
                pgiVarA.a();
            }
        }
        pp6Var.getClass();
        kv6VarB.getClass();
    }
}
