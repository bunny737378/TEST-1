package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ejd implements gjd {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ijd t;
    public final /* synthetic */ pr0 u;

    public /* synthetic */ ejd(ijd ijdVar, pr0 pr0Var, byte b) {
        this.q = b;
        this.t = ijdVar;
        this.u = pr0Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x008b A[Catch: all -> 0x0110, TryCatch #1 {all -> 0x0110, blocks: (B:20:0x0085, B:22:0x008b, B:24:0x009b, B:25:0x00a7), top: B:53:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x009b A[Catch: all -> 0x0110, TryCatch #1 {all -> 0x0110, blocks: (B:20:0x0085, B:22:0x008b, B:24:0x009b, B:25:0x00a7), top: B:53:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f2 A[LOOP:4: B:33:0x00ec->B:35:0x00f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0 A[SYNTHETIC] */
    @Override // defpackage.gjd
    public final Object apply(Object obj) {
        HashMap map;
        StringBuilder sb;
        int i;
        Cursor cursorQuery;
        ListIterator listIterator;
        yq0 yq0Var;
        long j;
        hq0 hq0VarC;
        long j2;
        Set hashSet;
        byte b = this.q;
        pr0 pr0Var = this.u;
        ijd ijdVar = this.t;
        switch (b) {
            case 0:
                Long lG = ijd.g((SQLiteDatabase) obj, pr0Var);
                if (lG == null) {
                    return Boolean.FALSE;
                }
                Cursor cursorRawQuery = ijdVar.c().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lG.toString()});
                try {
                    return Boolean.valueOf(cursorRawQuery.moveToNext());
                } finally {
                    cursorRawQuery.close();
                }
            default:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                jq0 jq0Var = ijdVar.v;
                ArrayList arrayListL = ijdVar.l(sQLiteDatabase, pr0Var, jq0Var.b);
                for (frb frbVar : frb.values()) {
                    if (frbVar != pr0Var.c) {
                        int size = jq0Var.b - arrayListL.size();
                        if (size <= 0) {
                            map = new HashMap();
                            sb = new StringBuilder("event_id IN (");
                            for (i = 0; i < arrayListL.size(); i++) {
                                sb.append(((yq0) arrayListL.get(i)).a);
                                if (i < arrayListL.size() - 1) {
                                    sb.append(',');
                                }
                            }
                            sb.append(')');
                            cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                            while (cursorQuery.moveToNext()) {
                                try {
                                    j2 = cursorQuery.getLong(0);
                                    hashSet = (Set) map.get(Long.valueOf(j2));
                                    if (hashSet == null) {
                                        hashSet = new HashSet();
                                        map.put(Long.valueOf(j2), hashSet);
                                    }
                                    hashSet.add(new hjd(cursorQuery.getString(1), cursorQuery.getString(2)));
                                } catch (Throwable th) {
                                    cursorQuery.close();
                                    throw th;
                                }
                            }
                            cursorQuery.close();
                            listIterator = arrayListL.listIterator();
                            while (listIterator.hasNext()) {
                                yq0Var = (yq0) listIterator.next();
                                j = yq0Var.a;
                                if (map.containsKey(Long.valueOf(j))) {
                                    hq0VarC = yq0Var.c.c();
                                    for (hjd hjdVar : (Set) map.get(Long.valueOf(j))) {
                                        hq0VarC.a(hjdVar.a, hjdVar.b);
                                    }
                                    listIterator.set(new yq0(j, yq0Var.b, hq0VarC.b()));
                                }
                            }
                            return arrayListL;
                        }
                        arrayListL.addAll(ijdVar.l(sQLiteDatabase, pr0Var.b(frbVar), size));
                    }
                }
                map = new HashMap();
                sb = new StringBuilder("event_id IN (");
                while (i < arrayListL.size()) {
                    sb.append(((yq0) arrayListL.get(i)).a);
                    if (i < arrayListL.size() - 1) {
                        sb.append(',');
                    }
                }
                sb.append(')');
                cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    j2 = cursorQuery.getLong(0);
                    hashSet = (Set) map.get(Long.valueOf(j2));
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(Long.valueOf(j2), hashSet);
                    }
                    hashSet.add(new hjd(cursorQuery.getString(1), cursorQuery.getString(2)));
                }
                cursorQuery.close();
                listIterator = arrayListL.listIterator();
                while (listIterator.hasNext()) {
                    yq0Var = (yq0) listIterator.next();
                    j = yq0Var.a;
                    if (map.containsKey(Long.valueOf(j))) {
                        hq0VarC = yq0Var.c.c();
                        while (r5.hasNext()) {
                            hq0VarC.a(hjdVar.a, hjdVar.b);
                        }
                        listIterator.set(new yq0(j, yq0Var.b, hq0VarC.b()));
                    }
                }
                return arrayListL;
        }
    }
}
