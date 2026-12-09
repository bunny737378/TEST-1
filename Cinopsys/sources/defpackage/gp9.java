package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gp9 extends ojg implements gt5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ String y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp9(ip9 ip9Var, wv0 wv0Var, String str, dp9 dp9Var, np9 np9Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = ip9Var;
        this.A = wv0Var;
        this.y = str;
        this.B = dp9Var;
        this.C = np9Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((gp9) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.C;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                return new gp9((ip9) this.z, (wv0) this.A, this.y, (dp9) obj2, (np9) obj, ja3Var);
            default:
                return new gp9((wgj) obj2, (wh9) obj, this.y, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0102  */
    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0118  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0134 A[SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Long lJ0;
        bgd bgdVar;
        Object objE;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        buj bujVar;
        if9 if9VarA;
        Long l;
        if9 if9Var;
        String str;
        String str2;
        String str3;
        String str4;
        String strConcat;
        byte b = this.w;
        Object obj2 = this.C;
        jc3 jc3Var = jc3.q;
        Object obj3 = this.B;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    uqi uqiVar = ((ip9) this.z).e;
                    wv0 wv0Var = (wv0) this.A;
                    ym9 ym9Var = ((dp9) obj3).e;
                    np9 np9Var = (np9) obj2;
                    un9 un9Var = np9Var.a;
                    vm9 vm9Var = np9Var.b;
                    this.x = true;
                    if (uqi.e(uqiVar, wv0Var, this.y, ym9Var, un9Var, vm9Var, this, 32) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            default:
                wgj wgjVar = (wgj) obj3;
                boolean z2 = this.x;
                if (z2) {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wgjVar = (wgj) this.A;
                    bgd bgdVar2 = (bgd) this.z;
                    d26.N(obj);
                    bgdVar = bgdVar2;
                    objE = obj;
                    wgjVar.getClass();
                    List list = (List) wgj.Y((pbd) objE, "credits");
                    bgdVar.getClass();
                    arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        if (e77.i(((zgj) obj4).b, "cast")) {
                            arrayList.add(obj4);
                        }
                    }
                    List<zgj> listN1 = ql2.n1(arrayList, new i7j((byte) 9));
                    arrayList2 = new ArrayList();
                    for (zgj zgjVar : listN1) {
                        bujVar = zgjVar.k;
                        if (bujVar == null) {
                            if9VarA = null;
                        } else {
                            l = bujVar.a;
                            if (l != null) {
                                String strValueOf = String.valueOf(l.longValue());
                                str = bujVar.c;
                                if (str == null) {
                                    str = "";
                                }
                                String str5 = str;
                                str2 = bujVar.h;
                                if (str2 != null || xcg.X0(str2)) {
                                    str3 = null;
                                } else {
                                    str3 = str2;
                                }
                                str4 = bujVar.i;
                                if (str4 == null) {
                                    strConcat = null;
                                } else {
                                    if (xcg.X0(str4)) {
                                        str4 = null;
                                    }
                                    if (str4 != null) {
                                        strConcat = "https://image.tmdb.org/t/p/w185".concat(str4);
                                    } else {
                                        strConcat = null;
                                    }
                                }
                                if9Var = new if9(strValueOf, str5, str3, strConcat, (String) null, (Integer) null, 48);
                            } else {
                                if9Var = null;
                            }
                            if (if9Var != null) {
                                if9VarA = if9.a(if9Var, zgjVar.d, null, 43);
                            } else {
                                if9VarA = null;
                            }
                        }
                        if (if9VarA != null) {
                            arrayList2.add(if9VarA);
                        }
                    }
                    arrayList3 = new ArrayList();
                    for (Object obj5 : list) {
                        if (e77.i(((zgj) obj5).b, "crew")) {
                            arrayList3.add(obj5);
                        }
                    }
                    return new jd9(ayc.k0(arrayList2), ayc.k0(bgd.p(arrayList3, dh3.a)), ayc.k0(bgd.p(arrayList3, dh3.b)));
                }
                d26.N(obj);
                String strW = wgj.W((wh9) obj2);
                if (strW != null && (lJ0 = edg.J0(this.y)) != null) {
                    long jLongValue = lJ0.longValue();
                    bgdVar = bgd.Q;
                    rcj rcjVar = wgjVar.b;
                    this.z = bgdVar;
                    this.A = wgjVar;
                    this.x = true;
                    bm2 bm2Var = rcjVar.a;
                    objE = bm2Var.e(qo6.b, strW + "/" + jLongValue + "/credits", tw.v, new xdi(bm2Var, (byte) 20), this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    wgjVar.getClass();
                    List list2 = (List) wgj.Y((pbd) objE, "credits");
                    bgdVar.getClass();
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        if (e77.i(((zgj) obj4).b, "cast")) {
                            arrayList.add(obj4);
                        }
                    }
                    List<zgj> listN2 = ql2.n1(arrayList, new i7j((byte) 9));
                    arrayList2 = new ArrayList();
                    while (r1.hasNext()) {
                        bujVar = zgjVar.k;
                        if (bujVar == null) {
                            if9VarA = null;
                        } else {
                            l = bujVar.a;
                            if (l != null) {
                                String strValueOf2 = String.valueOf(l.longValue());
                                str = bujVar.c;
                                if (str == null) {
                                    str = "";
                                }
                                String str6 = str;
                                str2 = bujVar.h;
                                if (str2 != null) {
                                    str3 = null;
                                } else {
                                    str3 = null;
                                }
                                str4 = bujVar.i;
                                if (str4 == null) {
                                    strConcat = null;
                                } else {
                                    if (xcg.X0(str4)) {
                                        str4 = null;
                                    }
                                    if (str4 != null) {
                                        strConcat = "https://image.tmdb.org/t/p/w185".concat(str4);
                                    } else {
                                        strConcat = null;
                                    }
                                }
                                if9Var = new if9(strValueOf2, str6, str3, strConcat, (String) null, (Integer) null, 48);
                            } else {
                                if9Var = null;
                            }
                            if (if9Var != null) {
                                if9VarA = if9.a(if9Var, zgjVar.d, null, 43);
                            } else {
                                if9VarA = null;
                            }
                        }
                        if (if9VarA != null) {
                            arrayList2.add(if9VarA);
                        }
                    }
                    arrayList3 = new ArrayList();
                    while (r0.hasNext()) {
                        if (e77.i(((zgj) obj5).b, "crew")) {
                            arrayList3.add(obj5);
                        }
                    }
                    return new jd9(ayc.k0(arrayList2), ayc.k0(bgd.p(arrayList3, dh3.a)), ayc.k0(bgd.p(arrayList3, dh3.b)));
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp9(wgj wgjVar, wh9 wh9Var, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.B = wgjVar;
        this.C = wh9Var;
        this.y = str;
    }
}
