package defpackage;

import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class qja extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ rja y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qja(rja rjaVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = rjaVar;
        this.z = z;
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((qja) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.z;
        rja rjaVar = this.y;
        switch (b) {
            case 0:
                return new qja(rjaVar, z, ja3Var, (byte) 0);
            case 1:
                return new qja(rjaVar, z, ja3Var, (byte) 1);
            case 2:
                return new qja(rjaVar, z, ja3Var, (byte) 2);
            case 3:
                return new qja(rjaVar, z, ja3Var, (byte) 3);
            case 4:
                return new qja(rjaVar, z, ja3Var, (byte) 4);
            case 5:
                return new qja(rjaVar, z, ja3Var, (byte) 5);
            case 6:
                return new qja(rjaVar, z, ja3Var, (byte) 6);
            default:
                return new qja(rjaVar, z, ja3Var, (byte) 7);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        rja rjaVar = this.y;
        boolean z = this.z;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    yia yiaVar = rjaVar.e;
                    this.x = true;
                    if (yiaVar.f(z, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                if (!z) {
                    return woiVar;
                }
                kck kckVar = (kck) rjaVar.f;
                kckVar.getClass();
                ef8 ef8Var = NotificationCheckWorker.p;
                bki.Y(kckVar.a);
                return woiVar;
            case 1:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    l0f l0fVar = rjaVar.c;
                    this.x = true;
                    if (l0fVar.e(z, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                rjaVar.h(z);
                return woiVar;
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    yia yiaVar2 = rjaVar.e;
                    this.x = true;
                    if (yiaVar2.g(z, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                if (!z) {
                    return woiVar;
                }
                kck kckVar2 = (kck) rjaVar.f;
                kckVar2.getClass();
                ef8 ef8Var2 = NotificationCheckWorker.p;
                bki.Y(kckVar2.a);
                return woiVar;
            case 3:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    yia yiaVar3 = rjaVar.e;
                    this.x = true;
                    return yiaVar3.j(z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    yia yiaVar4 = rjaVar.e;
                    this.x = true;
                    return yiaVar4.k(z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z6) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    o72 o72Var = rjaVar.d;
                    this.x = true;
                    return o72Var.e(z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z7) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    l0f l0fVar2 = rjaVar.c;
                    this.x = true;
                    if (l0fVar2.h(z, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                rjaVar.h(z);
                return woiVar;
            default:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    l0f l0fVar3 = rjaVar.c;
                    this.x = true;
                    if (l0fVar3.i(z, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                rjaVar.h(z);
                return woiVar;
        }
    }
}
