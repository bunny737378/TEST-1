package defpackage;

import android.content.res.Resources;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class bg0 extends ojg implements ut5 {
    public final /* synthetic */ mg0 A;
    public final /* synthetic */ dw6 B;
    public final /* synthetic */ String C;
    public final /* synthetic */ boolean D;
    public boolean w;
    public final /* synthetic */ cyf x;
    public final /* synthetic */ Resources y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg0(cyf cyfVar, Resources resources, int i, mg0 mg0Var, dw6 dw6Var, String str, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = cyfVar;
        this.y = resources;
        this.z = i;
        this.A = mg0Var;
        this.B = dw6Var;
        this.C = str;
        this.D = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((bg0) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new bg0(this.x, this.y, this.z, this.A, this.B, this.C, this.D, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        bg0 bg0Var;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            int i = this.z;
            Resources resources = this.y;
            String string = resources.getString(i);
            string.getClass();
            String string2 = resources.getString(R.string.undo);
            this.w = true;
            bg0Var = this;
            obj = cyf.b(this.x, string, string2, xxf.q, bg0Var, 4);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            bg0Var = this;
        }
        if (((hyf) obj) == hyf.t) {
            mg0 mg0Var = bg0Var.A;
            mg0Var.getClass();
            dw6 dw6Var = bg0Var.B;
            dw6Var.getClass();
            bg0 bg0Var2 = bg0Var;
            i53.A(e9e.r(mg0Var), null, null, new kg0(bg0Var2.C, mg0Var, dw6Var, bg0Var2.D, (ja3) null), 3);
        }
        return woi.a;
    }
}
