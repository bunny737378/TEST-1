package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class th8 implements q2g, gjd {
    public final /* synthetic */ long q;
    public final /* synthetic */ Object t;

    public /* synthetic */ th8(long j, pr0 pr0Var) {
        this.q = j;
        this.t = pr0Var;
    }

    @Override // defpackage.q2g
    public final boolean a() {
        MainActivity mainActivity = (MainActivity) this.t;
        int i = MainActivity.M0;
        l7h l7hVar = mainActivity.T;
        if (l7hVar == null) {
            e77.X("themePreferencesManager");
            throw null;
        }
        if (((m7h) l7hVar.b.q.getValue()).g) {
            return false;
        }
        gu3 gu3Var = gu3.a;
        return gu3.w() - this.q < 1500;
    }

    @Override // defpackage.gjd
    public final Object apply(Object obj) {
        pr0 pr0Var = (pr0) this.t;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.q));
        String str = pr0Var.a;
        frb frbVar = pr0Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(grb.a(frbVar))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(grb.a(frbVar)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public /* synthetic */ th8(MainActivity mainActivity, long j) {
        this.t = mainActivity;
        this.q = j;
    }
}
