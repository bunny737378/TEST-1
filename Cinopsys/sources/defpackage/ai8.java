package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class ai8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ MainActivity x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ai8(MainActivity mainActivity, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = mainActivity;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((ai8) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            default:
                return ((ai8) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        MainActivity mainActivity = this.x;
        switch (b) {
            case 0:
                return new ai8(mainActivity, ja3Var, (byte) 0);
            default:
                return new ai8(mainActivity, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        MainActivity mainActivity = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                mainActivity.s().b(qo.a);
                return woi.a;
            default:
                d26.N(obj);
                ef8 ef8Var = t8k.a;
                Context applicationContext = mainActivity.getApplicationContext();
                applicationContext.getClass();
                return Boolean.valueOf(t8k.a(applicationContext));
        }
    }
}
