package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bz9 implements gt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ osh u;
    public final /* synthetic */ hc3 v;
    public final /* synthetic */ Context w;
    public final /* synthetic */ do7 x;

    public /* synthetic */ bz9(boolean z, osh oshVar, hc3 hc3Var, do7 do7Var, Context context) {
        this.t = z;
        this.u = oshVar;
        this.v = hc3Var;
        this.x = do7Var;
        this.w = context;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        do7 do7Var = this.x;
        Context context = this.w;
        hc3 hc3Var = this.v;
        osh oshVar = this.u;
        boolean z = this.t;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                if (z && !xcg.X0(str)) {
                    oshVar.b(str);
                    i53.A(hc3Var, null, null, new os3(do7Var, null, (byte) 4), 3);
                } else {
                    List list = rsh.a;
                    ez1.P(context, "https://www.youtube.com/watch?v=".concat(str));
                }
                break;
            default:
                str.getClass();
                if (z && !xcg.X0(str)) {
                    oshVar.b(str);
                    i53.A(hc3Var, null, null, new os3(do7Var, null, (byte) 11), 3);
                } else {
                    List list2 = rsh.a;
                    ez1.P(context, "https://www.youtube.com/watch?v=".concat(str));
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ bz9(boolean z, osh oshVar, hc3 hc3Var, Context context, do7 do7Var) {
        this.t = z;
        this.u = oshVar;
        this.v = hc3Var;
        this.w = context;
        this.x = do7Var;
    }
}
