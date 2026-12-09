package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class wh8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ MainActivity y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wh8(MainActivity mainActivity, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mainActivity;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((wh8) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
            case 1:
                return ((wh8) v(ja3Var, hc3Var)).x(woiVar);
            case 2:
                return ((wh8) v(ja3Var, hc3Var)).x(woiVar);
            default:
                return ((wh8) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        MainActivity mainActivity = this.y;
        switch (b) {
            case 0:
                return new wh8(mainActivity, ja3Var, (byte) 0);
            case 1:
                return new wh8(mainActivity, ja3Var, (byte) 1);
            case 2:
                return new wh8(mainActivity, ja3Var, (byte) 2);
            default:
                return new wh8(mainActivity, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        MainActivity mainActivity = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zsg zsgVar = mainActivity.h0;
                if (zsgVar == null) {
                    e77.X("syncPreferencesManager");
                    throw null;
                }
                oyc oycVar = zsgVar.e;
                c28 c28Var = c28.v;
                this.x = true;
                oycVar.q.a(c28Var, this);
                return jc3Var;
            case 1:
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
                bbb bbbVar = mainActivity.u0;
                if (bbbVar != null) {
                    this.x = true;
                    return bbbVar.a(this) == jc3Var ? jc3Var : woiVar;
                }
                e77.X("pendingDeepLinkPreferences");
                throw null;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    zj zjVarR = mainActivity.r();
                    this.x = true;
                    return zjVarR.e(true, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    s77 s77VarV = mainActivity.v();
                    this.x = true;
                    return s77VarV.a(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
