package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class g5a extends ojg implements ut5 {
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ Context y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5a(boolean z, Context context, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = context;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((g5a) v(ja3Var, hc3Var)).x(woiVar);
            default:
                ((g5a) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Context context = this.y;
        switch (b) {
            case 0:
                return new g5a(context, ja3Var);
            default:
                return new g5a(this.x, context, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Context context = this.y;
        switch (b) {
            case 0:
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
                px5 px5Var = new px5(context);
                this.x = true;
                Object objA = px5Var.a(this);
                jc3 jc3Var = jc3.q;
                return objA == jc3Var ? jc3Var : woiVar;
            default:
                d26.N(obj);
                if (this.x) {
                    Toast.makeText(context, R.string.sync_picker_drive_signin_failed_hint, 1).show();
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5a(Context context, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = context;
    }
}
