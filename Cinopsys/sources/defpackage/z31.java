package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class z31 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ Context x;
    public final /* synthetic */ e4a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z31(Context context, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = context;
        this.y = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((z31) v(ja3Var, hc3Var)).x(woiVar);
                break;
            case 1:
                ((z31) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((z31) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        e4a e4aVar = this.y;
        Context context = this.x;
        switch (b) {
            case 0:
                return new z31(context, e4aVar, ja3Var, (byte) 0);
            case 1:
                return new z31(context, e4aVar, ja3Var, (byte) 1);
            default:
                return new z31(context, e4aVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Context context = this.x;
        e4a e4aVar = this.y;
        switch (b) {
            case 0:
                d26.N(obj);
                if (((lhe) e4aVar.getValue()).g1) {
                    Toast.makeText(context, R.string.settings_local_restore_success, 0).show();
                }
                break;
            case 1:
                d26.N(obj);
                if (((lhe) e4aVar.getValue()).h1) {
                    Toast.makeText(context, R.string.settings_local_restore_failed, 1).show();
                }
                break;
            default:
                d26.N(obj);
                if (((lhe) e4aVar.getValue()).n1) {
                    Toast.makeText(context, R.string.settings_local_backup_delete_failed, 1).show();
                }
                break;
        }
        return woiVar;
    }
}
