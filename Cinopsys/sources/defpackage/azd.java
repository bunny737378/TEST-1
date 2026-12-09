package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class azd extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public byte x;
    public /* synthetic */ Object y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ azd(wzd wzdVar, int i, String str, boolean z, tyd tydVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = wzdVar;
        this.z = i;
        this.A = str;
        this.B = z;
        this.C = tydVar;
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
            case 1:
                break;
        }
        return ((azd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                return new azd((wzd) this.y, this.z, this.A, this.B, (tyd) obj2, ja3Var, (byte) 0);
            case 1:
                return new azd((wzd) this.y, this.z, this.A, this.B, (tyd) obj2, ja3Var, (byte) 1);
            default:
                int i = this.z;
                String str = this.A;
                azd azdVar = new azd(this.B, (j6h) obj2, i, str, ja3Var);
                azdVar.y = obj;
                return azdVar;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        n5g n5gVar;
        Object value;
        n5g n5gVar2;
        ced cedVar;
        wzd wzdVar;
        fy6 fy6Var;
        Object objN;
        Object value2;
        n5g n5gVar3;
        woi woiVar;
        Object value3;
        jc3 jc3Var;
        int i;
        byte b;
        n5g n5gVar4;
        fy6 fy6Var2;
        Object objN2;
        fy6 fy6Var3;
        Object value4;
        Object acdVar;
        Object objK;
        Object objF;
        pbd pbdVar;
        byte b2 = this.w;
        woi woiVar2 = woi.a;
        ced cedVar2 = ced.q;
        int i2 = this.z;
        jc3 jc3Var2 = jc3.q;
        Object obj2 = this.C;
        switch (b2) {
            case 0:
                ced cedVar3 = cedVar2;
                int i3 = i2;
                tyd tydVar = (tyd) obj2;
                wzd wzdVar2 = (wzd) this.y;
                fy6 fy6Var4 = wzdVar2.s;
                n5g n5gVar5 = wzdVar2.z;
                byte b3 = this.x;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            d26.N(obj);
                            wzdVar = wzdVar2;
                            fy6Var = fy6Var4;
                            n5gVar2 = n5gVar5;
                            cedVar = cedVar3;
                            objN = obj;
                        } else {
                            if (b3 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d26.N(obj);
                            wzdVar = wzdVar2;
                            fy6Var = fy6Var4;
                            i3 = i3;
                        }
                        fy6Var.a(cedVar3);
                        wzdVar.l(i3);
                        return woiVar2;
                    }
                    d26.N(obj);
                    w6j w6jVar = wzdVar2.k;
                    String str = wzdVar2.v;
                    int i4 = this.z;
                    n5gVar = n5gVar5;
                    try {
                        String str2 = this.A;
                        boolean z = this.B;
                        String str3 = tydVar.j;
                        String str4 = str3.length() > 0 ? str3 : null;
                        Integer num = tydVar.l;
                        Integer num2 = wzdVar2.w;
                        Double d = tydVar.m;
                        Boolean boolValueOf = Boolean.valueOf(tydVar.q);
                        this.x = (byte) 1;
                        n5gVar2 = n5gVar;
                        String str5 = str4;
                        cedVar = cedVar3;
                        wzdVar = wzdVar2;
                        fy6Var = fy6Var4;
                        try {
                            objN = w6j.n(w6jVar, str, i4, str2, z, str5, num, num2, null, null, d, boolValueOf, this, 768);
                            if (objN != jc3Var2) {
                            }
                            return jc3Var2;
                        } catch (Exception e) {
                            e = e;
                            n5gVar = n5gVar2;
                            do {
                                value = n5gVar.getValue();
                            } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, e.getMessage(), false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -131, 536870911)));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        do {
                            value = n5gVar.getValue();
                        } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, e.getMessage(), false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -131, 536870911)));
                    }
                    wk8 wk8Var = (wk8) objN;
                    while (true) {
                        Object value5 = n5gVar2.getValue();
                        n5g n5gVar6 = n5gVar2;
                        if (n5gVar6.i(value5, tyd.a((tyd) value5, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -3, 536870911))) {
                            if (!(wk8Var instanceof uk8)) {
                                this.x = (byte) 2;
                                if (fy6Var.b(this) != jc3Var2) {
                                    cedVar3 = cedVar;
                                    fy6Var.a(cedVar3);
                                    wzdVar.l(i3);
                                }
                                return jc3Var2;
                            }
                            do {
                                value2 = n5gVar6.getValue();
                            } while (!n5gVar6.i(value2, tyd.a((tyd) value2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, ((uk8) wk8Var).a, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -129, 536870911)));
                            return woiVar2;
                        }
                        n5gVar2 = n5gVar6;
                    }
                } catch (Exception e3) {
                    e = e3;
                    n5gVar = n5gVar5;
                }
                break;
            case 1:
                tyd tydVar2 = (tyd) obj2;
                wzd wzdVar3 = (wzd) this.y;
                fy6 fy6Var5 = wzdVar3.s;
                n5g n5gVar7 = wzdVar3.z;
                byte b4 = this.x;
                try {
                    if (b4 != 0) {
                        if (b4 == 1) {
                            d26.N(obj);
                            i = i2;
                            fy6Var2 = fy6Var5;
                            n5gVar4 = n5gVar7;
                            woiVar = woiVar2;
                            objN2 = obj;
                            jc3Var = jc3Var2;
                            b = 2;
                        } else {
                            if (b4 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d26.N(obj);
                            wzdVar3 = wzdVar3;
                            i = i2;
                            fy6Var3 = fy6Var5;
                            woiVar = woiVar2;
                        }
                        fy6Var3.a(cedVar2);
                        wzdVar3.l(i);
                        return woiVar;
                    }
                    d26.N(obj);
                    w6j w6jVar2 = wzdVar3.k;
                    String str6 = wzdVar3.v;
                    int i5 = this.z;
                    String str7 = this.A;
                    boolean z2 = this.B;
                    String str8 = tydVar2.j;
                    if (str8.length() <= 0) {
                        str8 = null;
                    }
                    Integer num3 = tydVar2.l;
                    String str9 = str8;
                    Integer num4 = wzdVar3.w;
                    Double d2 = tydVar2.m;
                    Boolean boolValueOf2 = Boolean.valueOf(tydVar2.q);
                    this.x = (byte) 1;
                    jc3Var = jc3Var2;
                    woiVar = woiVar2;
                    i = i2;
                    b = 2;
                    n5gVar4 = n5gVar7;
                    fy6Var2 = fy6Var5;
                    try {
                        objN2 = w6j.n(w6jVar2, str6, i5, str7, z2, str9, num3, num4, null, null, d2, boolValueOf2, this, 768);
                        if (objN2 != jc3Var) {
                        }
                        return jc3Var;
                    } catch (Exception e4) {
                        e = e4;
                        n5gVar3 = n5gVar4;
                        do {
                            value3 = n5gVar3.getValue();
                        } while (!n5gVar3.i(value3, tyd.a((tyd) value3, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, e.getMessage(), false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -131, 536870911)));
                        return woiVar;
                    }
                    wk8 wk8Var2 = (wk8) objN2;
                    while (true) {
                        Object value6 = n5gVar4.getValue();
                        n5gVar3 = n5gVar4;
                        try {
                            if (n5gVar3.i(value6, tyd.a((tyd) value6, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -3, 536870911))) {
                                if (!(wk8Var2 instanceof uk8)) {
                                    this.x = b;
                                    fy6Var3 = fy6Var2;
                                    if (fy6Var3.b(this) != jc3Var) {
                                        fy6Var3.a(cedVar2);
                                        wzdVar3.l(i);
                                    }
                                    return jc3Var;
                                }
                                do {
                                    value4 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value4, tyd.a((tyd) value4, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, ((uk8) wk8Var2).a, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -129, 536870911)));
                                return woiVar;
                            }
                            n5gVar4 = n5gVar3;
                        } catch (Exception e5) {
                            e = e5;
                            do {
                                value3 = n5gVar3.getValue();
                            } while (!n5gVar3.i(value3, tyd.a((tyd) value3, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, e.getMessage(), false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -131, 536870911)));
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    n5gVar3 = n5gVar7;
                    woiVar = woiVar2;
                }
                break;
            default:
                j6h j6hVar = (j6h) obj2;
                byte b5 = this.x;
                try {
                    if (b5 == 0) {
                        d26.N(obj);
                        zmh zmhVar = j6hVar.a;
                        if (this.B) {
                            this.y = null;
                            this.x = (byte) 1;
                            objF = zmhVar.f(i2, this, "null");
                            if (objF == jc3Var2) {
                                return jc3Var2;
                            }
                            pbdVar = (pbd) objF;
                        } else {
                            this.y = null;
                            this.x = (byte) 2;
                            objK = zmhVar.k(i2, this, "null");
                            if (objK == jc3Var2) {
                                return jc3Var2;
                            }
                            pbdVar = (pbd) objK;
                        }
                    } else if (b5 == 1) {
                        d26.N(obj);
                        objF = obj;
                        pbdVar = (pbd) objF;
                    } else {
                        if (b5 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objK = obj;
                        pbdVar = (pbd) objK;
                    }
                    if (!pbdVar.a()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    ijh ijhVar = (ijh) pbdVar.d;
                    List list = ijhVar != null ? ijhVar.b : null;
                    if (list == null) {
                        list = mp4.q;
                    }
                    acdVar = z6e.e0(list);
                    Throwable thA = dcd.a(acdVar);
                    if (thA != null) {
                        if (thA instanceof CancellationException) {
                            throw thA;
                        }
                        leg.X0(j6hVar.b.a, thA, "TMDB images failed for ".concat(this.A), true);
                    }
                    return new dcd(acdVar);
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public azd(boolean z, j6h j6hVar, int i, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.B = z;
        this.C = j6hVar;
        this.z = i;
        this.A = str;
    }
}
