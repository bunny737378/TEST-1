package defpackage;

import android.util.Log;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class sy3 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sy3(Object obj, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.z = obj;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        byte b2 = 3;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                sy3 sy3Var = new sy3((int) b2, (ja3) obj3, (byte) 0);
                sy3Var.y = (dib) obj;
                sy3Var.z = obj2;
                return sy3Var.x(woiVar);
            case 1:
                sy3 sy3Var2 = new sy3((int) b2, (ja3) obj3, (byte) 1);
                sy3Var2.y = (dib) obj;
                sy3Var2.z = (xp6) obj2;
                return sy3Var2.x(woiVar);
            case 2:
                sy3 sy3Var3 = new sy3(this.z, (ja3) obj3, (byte) 2);
                sy3Var3.y = (dib) obj;
                return sy3Var3.x(woiVar);
            case 3:
                sy3 sy3Var4 = new sy3((wt5) this.z, (ja3) obj3, b2);
                sy3Var4.y = (dib) obj;
                return sy3Var4.x(woiVar);
            case 4:
                sy3 sy3Var5 = new sy3((int) b2, (ja3) obj3, (byte) 4);
                sy3Var5.y = (sg5) obj;
                sy3Var5.z = (Throwable) obj2;
                return sy3Var5.x(woiVar);
            case 5:
                sy3 sy3Var6 = new sy3(this.z, (ja3) obj3, (byte) 5);
                sy3Var6.y = (dib) obj;
                return sy3Var6.x(woiVar);
            default:
                sy3 sy3Var7 = new sy3((int) b2, (ja3) obj3, (byte) 6);
                sy3Var7.y = (t8e) obj;
                sy3Var7.z = (ip6) obj2;
                return sy3Var7.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        qua ry3Var;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                dib dibVar = (dib) this.y;
                Object obj2 = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Object obj3 = dibVar.q;
                if (((ip6) obj3).c.n("Accept") == null) {
                    ((ip6) obj3).c.i("Accept", "*/*");
                }
                ip6 ip6Var = (ip6) obj3;
                o83 o83VarU = ul8.u(ip6Var);
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (o83VarU == null) {
                        o83VarU = n83.a();
                    }
                    ry3Var = new mzg(str, o83VarU);
                } else if (obj2 instanceof byte[]) {
                    ry3Var = new qy3(o83VarU, obj2);
                } else if (obj2 instanceof zs1) {
                    ry3Var = new ry3(dibVar, o83VarU, obj2);
                } else if (obj2 instanceof qua) {
                    ry3Var = (qua) obj2;
                } else {
                    obj2.getClass();
                    ry3Var = obj2 instanceof InputStream ? new ry3(ip6Var, o83VarU, obj2) : null;
                }
                if ((ry3Var != null ? ry3Var.b() : null) == null) {
                    return woiVar;
                }
                ((Map) ip6Var.c.q).remove("Content-Type");
                ff8 ff8Var = uy3.a;
                if (v7h.d0(ff8Var)) {
                    ff8Var.i("Transformed with default transformers request body for " + ip6Var.a + " from " + r1d.a(obj2.getClass()));
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return dibVar.d(this, ry3Var) == jc3Var ? jc3Var : woiVar;
            case 1:
                dib dibVar2 = (dib) this.y;
                xp6 xp6Var = (xp6) this.z;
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
                aki akiVar = xp6Var.a;
                Object obj4 = xp6Var.b;
                if (!(obj4 instanceof zs1) || !akiVar.a.equals(r1d.a(InputStream.class))) {
                    return woiVar;
                }
                xp6 xp6Var2 = new xp6(akiVar, k2g.s((zs1) obj4, ick.X(((ln6) dibVar2.q).i())));
                this.y = null;
                this.z = null;
                this.x = true;
                return dibVar2.d(this, xp6Var2) == jc3Var ? jc3Var : woiVar;
            case 2:
                dib dibVar3 = (dib) this.y;
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        this.y = dibVar3;
                        this.x = true;
                        obj = dibVar3.c(this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                } catch (Throwable th) {
                    ehd ehdVar = ((jn6) this.z).A;
                    jy1 jy1Var = leg.d;
                    ((ln6) dibVar3.q).d();
                    ehdVar.getClass();
                    lra.z(((ra3) ehdVar.q).a(jy1Var));
                    throw th;
                }
            case 3:
                dib dibVar4 = (dib) this.y;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wt5 wt5Var = (wt5) this.z;
                woa woaVar = new woa();
                Object obj5 = dibVar4.q;
                Object objB = dibVar4.b();
                this.y = null;
                this.x = true;
                return wt5Var.n(woaVar, obj5, objB, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sg5 sg5Var = (sg5) this.y;
                Log.w("FirebaseSessions", "Failed to read config values: " + ((Throwable) this.z));
                eae eaeVar = akd.P;
                this.y = null;
                this.x = true;
                return sg5Var.m(eaeVar, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                dib dibVar5 = (dib) this.y;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ut5 ut5Var = (ut5) this.z;
                Object obj6 = dibVar5.q;
                this.y = null;
                this.x = true;
                return ut5Var.p(obj6, this) == jc3Var ? jc3Var : woiVar;
            default:
                t8e t8eVar = (t8e) this.y;
                ip6 ip6Var2 = (ip6) this.z;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (!((Map) ip6Var2.c.q).containsKey("Content-Type")) {
                    ip6Var2.c.i("Content-Type", "application/json");
                }
                this.y = null;
                this.z = null;
                this.x = true;
                Object objA = t8eVar.q.a(ip6Var2, this);
                return objA == jc3Var ? jc3Var : objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sy3(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
