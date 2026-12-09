package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x85 {
    public long a;
    public Object b;
    public Object c;

    public x85(byte b) {
        switch (b) {
            case 1:
                this.b = new sxi();
                this.c = new sxi();
                break;
            default:
                this.b = tl8.B(n95.q);
                this.c = new c4b(0);
                break;
        }
    }

    public final j56 a(f56 f56Var, long j) {
        f56Var.getClass();
        j56 j56Var = (j56) this.c;
        if (j56Var != null) {
            if (j56Var.s || this.a != j) {
                j56Var = null;
            }
            if (j56Var != null) {
                return j56Var;
            }
        }
        c();
        j56 j56VarB = f56Var.b();
        this.c = j56VarB;
        this.b = f56Var;
        this.a = j;
        return j56VarB;
    }

    public final void b(long j, long j2) {
        ((sxi) this.b).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
        ((sxi) this.c).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
    }

    public final void c() {
        f56 f56Var;
        j56 j56Var = (j56) this.c;
        if (j56Var != null) {
            if (j56Var.s) {
                j56Var = null;
            }
            if (j56Var != null && (f56Var = (f56) this.b) != null) {
                f56Var.a(j56Var);
            }
        }
        this.c = null;
        this.b = null;
        this.a = 0L;
    }

    public final float d() {
        f4b f4bVar = (f4b) this.b;
        if (w85.a[((n95) f4bVar.getValue()).ordinal()] == 1) {
            return -1.0f;
        }
        gu3 gu3Var = gu3.a;
        float fC = (gu3.C() - this.a) / 1.0E9f;
        boolean zJ = bs.j();
        boolean z = ((n95) f4bVar.getValue()) == n95.t;
        if (zJ && z) {
            return zsk.t(fC, 0.0f, 22.0f);
        }
        return 22.0f;
    }

    public final List e() {
        List list;
        wzk wzkVar = (wzk) this.c;
        ArrayList arrayList = new ArrayList();
        String str = (String) this.b;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = wzkVar.S0().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime", "elapsed_time"}, "app_id = ? and rowid > ?", new String[]{str, String.valueOf(this.a)}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(3);
                        boolean z = cursorQuery.getLong(5) == 1;
                        long j3 = cursorQuery.getLong(6);
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j > this.a) {
                            this.a = j;
                        }
                        try {
                            k6l k6lVar = (k6l) ybl.L0(n6l.J(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            k6lVar.o(string);
                            long j4 = cursorQuery.getLong(2);
                            k6lVar.c();
                            ((n6l) k6lVar.t).Q(j4);
                            k6lVar.c();
                            ((n6l) k6lVar.t).t(j3);
                            arrayList.add(new uzk(j, j2, z, (n6l) k6lVar.e()));
                        } catch (IOException e) {
                            wzkVar.d().x.c(k2l.d0(str), e, "Data loss. Failed to merge raw event. appId");
                        }
                    } while (cursorQuery.moveToNext());
                    list = arrayList;
                } else {
                    list = Collections.EMPTY_LIST;
                }
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        } catch (SQLiteException e2) {
            wzkVar.d().x.c(k2l.d0(str), e2, "Data loss. Error querying raw events batch. appId");
            list = arrayList;
        }
        return list;
    }
}
