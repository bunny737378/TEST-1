package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class jld extends pzi {
    public final wkd b;
    public final mmd c;
    public final qwf d;
    public final ef8 e = new ef8("SavedFilterDetailVM");
    public final n5g f;
    public final oyc g;
    public yld h;
    public int i;
    public int j;

    public jld(wkd wkdVar, mmd mmdVar, qwf qwfVar) {
        this.b = wkdVar;
        this.c = mmdVar;
        this.d = qwfVar;
        deb debVar = deb.v;
        dvf dvfVar = dvf.t;
        n5g n5gVarA = o5g.a(new ald("", "", "", dvfVar, false, dvfVar, true, false, false, true, 0, false, false, false, debVar));
        this.f = n5gVarA;
        this.g = rn3.s(n5gVarA);
        this.i = 1;
        e(false);
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new fld(this, ja3Var, (byte) 0), 3);
        i53.A(e9e.r(this), null, null, new fld(this, ja3Var, (byte) 1), 3);
    }

    public final void e(boolean z) {
        i53.A(e9e.r(this), null, null, new hld(this, z, null, (byte) 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e4 A[LOOP:3: B:49:0x00e4->B:88:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:56:0x012e A[LOOP:2: B:56:0x012e->B:86:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(yld yldVar, int i, la3 la3Var) {
        ild ildVar;
        int i2;
        int i3;
        Object value;
        ald aldVar;
        pbd pbdVar;
        Object value2;
        ald aldVar2;
        ald aldVarA;
        Object value3;
        ald aldVar3;
        ArrayList arrayList;
        if (la3Var instanceof ild) {
            ildVar = (ild) la3Var;
            int i4 = ildVar.y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ildVar.y = i4 - Integer.MIN_VALUE;
            } else {
                ildVar = new ild(this, la3Var);
            }
        } else {
            ildVar = new ild(this, la3Var);
        }
        Object objT = ildVar.w;
        int i5 = ildVar.y;
        ef8 ef8Var = this.e;
        n5g n5gVar = this.f;
        try {
            if (i5 == 0) {
                d26.N(objT);
                try {
                    mmd mmdVar = this.c;
                    i2 = i;
                    try {
                        ildVar.v = i2;
                        ildVar.y = 1;
                        objT = i53.T(mmdVar.d, new ts3(yldVar, mmdVar, 1, 30, null, (byte) 1), ildVar);
                        jc3 jc3Var = jc3.q;
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                        i3 = i2;
                    } catch (bo6 e) {
                        e = e;
                        i3 = i2;
                        pbdVar = e.q;
                        leg.X0(ef8Var.a, null, bjb.C(pbdVar.a, "load failed http "), false);
                        if (i3 == this.j) {
                            do {
                                value2 = n5gVar.getValue();
                                aldVar2 = (ald) value2;
                                int i6 = pbdVar.a;
                                if (i6 == 429) {
                                    aldVarA = ald.a(aldVar2, null, null, null, null, false, null, false, false, false, false, 0, ((k0) aldVar2.f).isEmpty(), false, false, null, 30399);
                                }
                            } while (!n5gVar.i(value2, aldVarA));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        i3 = i2;
                        leg.X0(ef8Var.a, null, bjb.p("load failed: ", e.getMessage()), false);
                        if (i3 == this.j) {
                            do {
                                value = n5gVar.getValue();
                                aldVar = (ald) value;
                            } while (!n5gVar.i(value, ald.a(aldVar, null, null, null, null, false, null, false, false, false, false, 0, ((k0) aldVar.f).isEmpty(), false, false, null, 30399)));
                        }
                    }
                } catch (bo6 e3) {
                    e = e3;
                    i2 = i;
                } catch (Exception e4) {
                    e = e4;
                    i2 = i;
                }
            } else {
                if (i5 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = ildVar.v;
                try {
                    d26.N(objT);
                } catch (bo6 e5) {
                    e = e5;
                    pbdVar = e.q;
                    leg.X0(ef8Var.a, null, bjb.C(pbdVar.a, "load failed http "), false);
                    if (i3 == this.j) {
                        do {
                            value2 = n5gVar.getValue();
                            aldVar2 = (ald) value2;
                            int i7 = pbdVar.a;
                            aldVarA = (i7 == 429 && 400 <= i7 && i7 < 500) ? ald.a(aldVar2, null, null, null, null, false, null, false, false, false, false, 0, false, true, false, null, 28351) : ald.a(aldVar2, null, null, null, null, false, null, false, false, false, false, 0, ((k0) aldVar2.f).isEmpty(), false, false, null, 30399);
                        } while (!n5gVar.i(value2, aldVarA));
                    }
                } catch (Exception e6) {
                    e = e6;
                    leg.X0(ef8Var.a, null, bjb.p("load failed: ", e.getMessage()), false);
                    if (i3 == this.j) {
                        do {
                            value = n5gVar.getValue();
                            aldVar = (ald) value;
                        } while (!n5gVar.i(value, ald.a(aldVar, null, null, null, null, false, null, false, false, false, false, 0, ((k0) aldVar.f).isEmpty(), false, false, null, 30399)));
                    }
                }
            }
            hmd hmdVar = (hmd) objT;
            if (i3 == this.j) {
                this.i = 2;
                do {
                    value3 = n5gVar.getValue();
                    aldVar3 = (ald) value3;
                    ArrayList arrayList2 = hmdVar.a;
                    HashSet hashSet = new HashSet();
                    arrayList = new ArrayList();
                    int size = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList2.get(i8);
                        i8++;
                        if (hashSet.add(((cmd) obj).a())) {
                            arrayList.add(obj);
                        }
                    }
                } while (!n5gVar.i(value3, ald.a(aldVar3, null, null, null, null, false, ayc.h0(arrayList), false, false, false, hmdVar.c, hmdVar.d, false, false, false, null, 30879)));
            }
            return woi.a;
        } catch (CancellationException e7) {
            throw e7;
        }
    }
}
