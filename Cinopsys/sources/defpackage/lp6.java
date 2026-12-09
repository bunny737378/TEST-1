package defpackage;

import com.cinopsys.movieshows.data.worker.SyncWorker;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class lp6 extends ojg implements vt5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp6(ja3 ja3Var, ff9 ff9Var, f42 f42Var) {
        super(3, ja3Var);
        this.w = (byte) 1;
        this.A = ff9Var;
        this.B = f42Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.B;
        switch (b) {
            case 0:
                lp6 lp6Var = new lp6((zh2) obj4, (ja3) obj3);
                lp6Var.z = (ip6) obj;
                lp6Var.A = (gt5) obj2;
                return lp6Var.x(woiVar);
            case 1:
                lp6 lp6Var2 = new lp6((ja3) obj3, (ff9) this.A, (f42) obj4);
                lp6Var2.y = (sg5) obj;
                lp6Var2.z = obj2;
                return lp6Var2.x(woiVar);
            case 2:
                lp6 lp6Var3 = new lp6((byte) 2, (ja3) obj3, (vt5) this.A, (jn6) obj4);
                lp6Var3.y = (w8e) obj;
                lp6Var3.z = (ip6) obj2;
                return lp6Var3.x(woiVar);
            case 3:
                lp6 lp6Var4 = new lp6((byte) 3, (ja3) obj3, (cug) this.A, (SyncWorker) obj4);
                lp6Var4.y = (hc3) obj;
                lp6Var4.z = (wkg) obj2;
                return lp6Var4.x(woiVar);
            default:
                lp6 lp6Var5 = new lp6((byte) 4, (ja3) obj3, (String) this.A, (dyj) obj4);
                lp6Var5.y = (t8e) obj;
                lp6Var5.z = (ip6) obj2;
                return lp6Var5.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        ufg ufgVar;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.B;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                ip6 ip6Var = (ip6) this.z;
                gt5 gt5Var = (gt5) this.A;
                boolean z = this.x;
                if (z) {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ufgVar = (ufg) this.y;
                    try {
                        d26.N(obj);
                        ufgVar.s0();
                        return woiVar;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            ufgVar.getClass();
                            ufgVar.g0(new vv2(th, false));
                            throw th;
                        } catch (Throwable th2) {
                            ufgVar.s0();
                            throw th2;
                        }
                    }
                }
                d26.N(obj);
                ufg ufgVar2 = new ufg(ip6Var.e);
                wb3 wb3VarR = ((zh2) obj2).a.u.R(akd.H);
                wb3VarR.getClass();
                ff8 ff8Var = mp6.a;
                ufgVar2.W(new pn6(((u97) wb3VarR).W(new pn6(ufgVar2, b2)), (byte) 2));
                try {
                    ip6Var.e = ufgVar2;
                    this.z = null;
                    this.A = null;
                    this.y = ufgVar2;
                    this.x = true;
                    if (gt5Var.j(this) == jc3Var) {
                        return jc3Var;
                    }
                    ufgVar = ufgVar2;
                    ufgVar.s0();
                    return woiVar;
                } catch (Throwable th3) {
                    th = th3;
                    ufgVar = ufgVar2;
                    ufgVar.getClass();
                    ufgVar.g0(new vv2(th, false));
                    throw th;
                }
            case 1:
                ff9 ff9Var = (ff9) this.A;
                sg5 sg5Var = (sg5) this.y;
                Object obj3 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarA0 = leg.a0(di5.b(new c83(ff9Var.g.b, (f42) obj2, new he9(3, null), (byte) 1), new wi(ja3Var, (Object) ff9Var, (byte) 7)));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, rg5VarA0, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                w8e w8eVar = (w8e) this.y;
                ip6 ip6Var2 = (ip6) this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                vt5 vt5Var = (vt5) this.A;
                t8e t8eVar = new t8e(w8eVar, ((jn6) obj2).u);
                this.y = null;
                this.z = null;
                this.x = true;
                Object objG = vt5Var.g(t8eVar, ip6Var2, this);
                return objG == jc3Var ? jc3Var : objG;
            case 3:
                SyncWorker syncWorker = (SyncWorker) obj2;
                cug cugVar = (cug) this.A;
                hc3 hc3Var = (hc3) this.y;
                wkg wkgVar = (wkg) this.z;
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    ef8 ef8Var = SyncWorker.i;
                    boolean z5 = cugVar.a;
                    boolean z6 = cugVar.b;
                    boolean z7 = wkgVar.b;
                    if ((!z5 && !z6) || !z7) {
                        ef8 ef8Var2 = SyncWorker.i;
                        Objects.toString(wkgVar.a);
                        ef8Var2.getClass();
                        return woiVar;
                    }
                    this.y = hc3Var;
                    this.z = wkgVar;
                    this.x = true;
                    obj = syncWorker.h(this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ef8 ef8Var3 = SyncWorker.i;
                Objects.toString(wkgVar.a);
                ef8Var3.getClass();
                if (!zBooleanValue) {
                    return woiVar;
                }
                i53.A(hc3Var, null, null, new vt((byte) 22, ja3Var, (Object) syncWorker, (Object) wkgVar), 3);
                return woiVar;
            default:
                t8e t8eVar2 = (t8e) this.y;
                ip6 ip6Var3 = (ip6) this.z;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ra6 ra6Var = ip6Var3.c;
                ra6Var.w("wetrakr-api-key", (String) this.A);
                ra6Var.w("wetrakr-api-version", "1");
                ra6Var.w("wetrakr-api-country", ((dyj) obj2).a());
                this.y = null;
                this.z = null;
                this.x = true;
                Object objA = t8eVar2.q.a(ip6Var3, this);
                return objA == jc3Var ? jc3Var : objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp6(zh2 zh2Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.w = (byte) 0;
        this.B = zh2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lp6(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(3, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
    }
}
