package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cw implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ cw(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                dw dwVar = (dw) obj5;
                tki tkiVarB = ((hn5) dwVar.w).b((gn5) obj, (po5) obj2, ((fo5) obj3).a, ((io5) obj4).a);
                if (tkiVarB instanceof ski) {
                    Object obj6 = ((ski) tkiVarB).q;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                w1 w1Var = new w1(tkiVarB, dwVar.D);
                dwVar.D = w1Var;
                return w1Var.f0();
            default:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                ((wgg) obj5).n(new xr5(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
        }
    }
}
