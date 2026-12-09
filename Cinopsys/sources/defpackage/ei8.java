package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class ei8 extends ojg implements ut5 {
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ kb0 y;
    public final /* synthetic */ MainActivity z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei8(kb0 kb0Var, MainActivity mainActivity, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = kb0Var;
        this.z = mainActivity;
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
        return ((ei8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        MainActivity mainActivity = this.z;
        kb0 kb0Var = this.y;
        switch (b) {
            case 0:
                return new ei8(mainActivity, kb0Var, ja3Var);
            default:
                return new ei8(kb0Var, mainActivity, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        MainActivity mainActivity = this.z;
        kb0 kb0Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    hg7 hg7Var = mainActivity.W;
                    if (hg7Var == null) {
                        e77.X("languagePreferencesManager");
                        throw null;
                    }
                    this.x = true;
                    if (hg7Var.a(kb0Var, this) == jc3Var) {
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
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                kg0 kg0Var = new kg0(kb0Var, mainActivity, null);
                this.x = true;
                Object objW = bv3.W(1000L, kg0Var, this);
                return objW == jc3Var ? jc3Var : objW;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei8(MainActivity mainActivity, kb0 kb0Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = mainActivity;
        this.y = kb0Var;
    }
}
