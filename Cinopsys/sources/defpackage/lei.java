package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class lei {
    public final x9i a;
    public final ew0 b;
    public final gx3 c;
    public final v4a d;
    public long e;
    public List f;
    public final LinkedHashSet g;

    public lei(x9i x9iVar, ew0 ew0Var, gx3 gx3Var) {
        x9iVar.getClass();
        ew0Var.getClass();
        gx3Var.getClass();
        this.a = x9iVar;
        this.b = ew0Var;
        this.c = gx3Var;
        new ef8("TraktTrendingSearch");
        this.d = new v4a();
        this.f = mp4.q;
        this.g = new LinkedHashSet();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, la3 la3Var) {
        iei ieiVar;
        List list;
        if (la3Var instanceof iei) {
            ieiVar = (iei) la3Var;
            int i = ieiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ieiVar.x = i - Integer.MIN_VALUE;
            } else {
                ieiVar = new iei(this, la3Var);
            }
        } else {
            ieiVar = new iei(this, la3Var);
        }
        iei ieiVar2 = ieiVar;
        Object objT = ieiVar2.v;
        int i2 = ieiVar2.x;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(objT);
                x9i x9iVar = this.a;
                ieiVar2.x = 1;
                objT = x9i.t(15, 26, ieiVar2, x9iVar, str, null);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objT);
            }
            pbd pbdVar = (pbd) objT;
            return (!pbdVar.a() || (list = (List) pbdVar.d) == null) ? mp4Var : list;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return mp4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object b(String str, String str2, String str3, la3 la3Var) {
        kei keiVar;
        Integer numG0;
        String str4;
        Object objV;
        int i;
        String str5;
        if (la3Var instanceof kei) {
            keiVar = (kei) la3Var;
            int i2 = keiVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                keiVar.A = i2 - Integer.MIN_VALUE;
            } else {
                keiVar = new kei(this, la3Var);
            }
        } else {
            keiVar = new kei(this, la3Var);
        }
        kei keiVar2 = keiVar;
        Object obj = keiVar2.y;
        int i3 = keiVar2.A;
        ew0 ew0Var = this.b;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            if (str2 != null && (numG0 = edg.G0(10, str2)) != null) {
                int iIntValue = numG0.intValue();
                String string = xcg.y1(str).toString();
                if (string.length() != 0) {
                    str4 = str3;
                    keiVar2.v = str4;
                    keiVar2.w = string;
                    keiVar2.x = iIntValue;
                    keiVar2.A = 1;
                    objV = bf3.v(ew0Var.m, keiVar2);
                    if (objV != jc3Var) {
                        i = iIntValue;
                        str5 = string;
                    }
                    return jc3Var;
                }
            }
            return woiVar;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i4 = keiVar2.x;
        String str6 = keiVar2.w;
        String str7 = keiVar2.v;
        d26.N(obj);
        i = i4;
        str5 = str6;
        objV = obj;
        str4 = str7;
        wv0 wv0Var = wv0.u;
        if (objV == wv0Var && ew0Var.b(wv0Var)) {
            if (this.g.add(str5 + "|" + i + "|" + str4)) {
                ps3 ps3Var = new ps3((Object) this, (Object) str5, i, (Object) str4, (ja3) null, (byte) 12);
                keiVar2.v = null;
                keiVar2.w = null;
                keiVar2.x = i;
                keiVar2.A = 2;
                if (i53.T(this.c, ps3Var, keiVar2) == jc3Var) {
                    return jc3Var;
                }
            }
        }
        return woiVar;
    }
}
