package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class li extends pzi {
    public final wv0 b;
    public final lh c;
    public final th d;
    public final gw0 e;
    public final jw7 f;
    public final ef8 g = new ef8("AddFromListsVM");
    public final n5g h;
    public final oyc i;
    public final LinkedHashMap j;
    public za8 k;
    public uoe l;
    public p4g m;
    public final Set n;

    public li(wv0 wv0Var, lh lhVar, th thVar, gw0 gw0Var, jw7 jw7Var) {
        this.b = wv0Var;
        this.c = lhVar;
        this.d = thVar;
        this.e = gw0Var;
        this.f = jw7Var;
        deb debVar = deb.v;
        n5g n5gVarA = o5g.a(new ei("", wv0Var, dvf.t, "watchlist", null, false, debVar, debVar, false, false, false));
        this.h = n5gVarA;
        this.i = rn3.s(n5gVarA);
        this.j = new LinkedHashMap();
        List listO = bn1.O(wh9.t, wh9.u);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (this.e.b(this.b, ty1.H, (wh9) obj)) {
                arrayList.add(obj);
            }
        }
        this.n = ql2.D1(arrayList);
        i53.A(e9e.r(this), null, null, new k6((Object) this, (ja3) null, (byte) 3), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(pz7 pz7Var, la3 la3Var) {
        hi hiVar;
        String str;
        String str2;
        if (la3Var instanceof hi) {
            hiVar = (hi) la3Var;
            int i = hiVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiVar.y = i - Integer.MIN_VALUE;
            } else {
                hiVar = new hi(this, la3Var);
            }
        } else {
            hiVar = new hi(this, la3Var);
        }
        Object objO = hiVar.w;
        int i2 = hiVar.y;
        String str3 = null;
        if (i2 == 0) {
            d26.N(objO);
            if (!this.n.contains(pz7Var.b)) {
                return Boolean.FALSE;
            }
            za8 za8Var = this.k;
            if (za8Var == null || (str2 = za8Var.s) == null) {
                uoe uoeVar = this.l;
                if (uoeVar != null) {
                    str3 = uoeVar.k;
                }
            } else {
                str3 = str2;
            }
            if (str3 != null) {
                Set set = gw0.b;
                wv0 wv0Var = this.b;
                wv0Var.getClass();
                if (wv0Var == wv0.v) {
                    hiVar.v = str3;
                    hiVar.y = 1;
                    th thVar = this.d;
                    thVar.getClass();
                    wh9 wh9Var = pz7Var.b;
                    objO = (wh9Var == wh9.u && pz7Var.c) ? "anime" : thVar.e.o(hiVar, wh9Var, pz7Var.a);
                    jc3 jc3Var = jc3.q;
                    if (objO == jc3Var) {
                        return jc3Var;
                    }
                    str = str3;
                }
            }
            return Boolean.TRUE;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = hiVar.v;
        d26.N(objO);
        return Boolean.valueOf(e77.i(objO, str));
    }

    public final void f(String str) {
        p4g p4gVar = this.m;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.m = i53.A(e9e.r(this), null, null, new ji(str, this, (ja3) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01df  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[LOOP:5: B:35:0x0086->B:130:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:73:0x013d A[Catch: Exception -> 0x014b, LOOP:2: B:71:0x0137->B:73:0x013d, LOOP_END, TRY_LEAVE, TryCatch #4 {Exception -> 0x014b, blocks: (B:21:0x0057, B:70:0x0128, B:71:0x0137, B:73:0x013d), top: B:119:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0154  */
    /* JADX WARN: Code duplicated, block: B:86:0x0167  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b8, code lost:
    
        if (r0 != r15) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f3, code lost:
    
        if (r0 != r15) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.la3 r25) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li.g(la3):java.lang.Object");
    }

    public final void h() {
        n5g n5gVar;
        Object value;
        Set setKeySet;
        do {
            n5gVar = this.h;
            value = n5gVar.getValue();
            setKeySet = this.j.keySet();
            setKeySet.getClass();
        } while (!n5gVar.i(value, ei.a((ei) value, null, null, null, null, false, null, ayc.m0(setKeySet), false, false, 1407)));
    }
}
