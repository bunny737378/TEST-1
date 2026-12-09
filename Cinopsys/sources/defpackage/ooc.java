package defpackage;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: classes3.dex */
public final class ooc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ String x;
    public final /* synthetic */ Context y;
    public final /* synthetic */ qnc z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ooc(String str, Context context, qnc qncVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = str;
        this.y = context;
        this.z = qncVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((ooc) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((ooc) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new ooc(this.x, this.y, this.z, ja3Var, (byte) 0);
            default:
                return new ooc(this.x, this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        qnc qncVar = this.z;
        Context context = this.y;
        String str = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                if (str != null) {
                    Toast.makeText(context, str, 0).show();
                    qncVar.b.a(new jac((byte) 28));
                }
                break;
            default:
                d26.N(obj);
                if (str != null) {
                    Toast.makeText(context, str, 0).show();
                    qncVar.b.a(new jac((byte) 28));
                }
                break;
        }
        return woiVar;
    }
}
