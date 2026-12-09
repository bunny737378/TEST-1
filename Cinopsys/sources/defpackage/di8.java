package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class di8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ MainActivity y;
    public final /* synthetic */ i97 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ di8(MainActivity mainActivity, i97 i97Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = mainActivity;
        this.z = i97Var;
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
        }
        return ((di8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        i97 i97Var = this.z;
        MainActivity mainActivity = this.y;
        switch (b) {
            case 0:
                return new di8(mainActivity, i97Var, ja3Var, (byte) 0);
            default:
                return new di8(mainActivity, i97Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = 0;
        ja3 ja3Var = null;
        switch (this.w) {
            case 0:
                i97 i97Var = this.z;
                MainActivity mainActivity = this.y;
                jc3 jc3Var = jc3.q;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        csb csbVar = mainActivity.K0;
                        if (csbVar == null) {
                            e77.X("privacyPreferencesManager");
                            throw null;
                        }
                        rg5 rg5VarA0 = leg.a0(csbVar.c);
                        ly0 ly0Var = new ly0((Object) mainActivity, (Object) i97Var, (byte) 18);
                        this.x = true;
                        if (rg5VarA0.a(ly0Var, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    i97Var.a(false);
                    gpd gpdVar = mainActivity.L0;
                    synchronized (gpdVar) {
                        gpdVar.b = false;
                        gpdVar.a(true);
                    }
                    return woi.a;
                } catch (Throwable th) {
                    i97Var.a(false);
                    gpd gpdVar2 = mainActivity.L0;
                    synchronized (gpdVar2) {
                        gpdVar2.b = false;
                        gpdVar2.a(true);
                        throw th;
                    }
                }
            default:
                woi woiVar = woi.a;
                jc3 jc3Var2 = jc3.q;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    MainActivity mainActivity2 = this.y;
                    ds7 ds7Var = ds7.w;
                    di8 di8Var = new di8(mainActivity2, this.z, ja3Var, b);
                    this.x = true;
                    Object objN = rn3.N(mainActivity2.h(), ds7Var, di8Var, this);
                    if (objN != jc3Var2) {
                        objN = woiVar;
                    }
                    if (objN == jc3Var2) {
                        return jc3Var2;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
