package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ne5 implements ka3, mx1, zoa, gjd, bvg {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ ne5(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    @Override // defpackage.gjd
    public final Object apply(Object obj) {
        long jInsert;
        byte[] bArrArray;
        ArrayList arrayList;
        ijd ijdVar;
        ArrayList arrayList2;
        int i;
        byte b = this.q;
        int i2 = 2;
        int i3 = 0;
        int i4 = 1;
        Object obj2 = this.v;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 4:
                ijd ijdVar2 = (ijd) obj4;
                iq0 iq0Var = (iq0) obj3;
                xp4 xp4Var = iq0Var.c;
                String str = iq0Var.a;
                pr0 pr0Var = (pr0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = ijdVar2.c().compileStatement("PRAGMA page_size").simpleQueryForLong() * ijdVar2.c().compileStatement("PRAGMA page_count").simpleQueryForLong();
                jq0 jq0Var = ijdVar2.v;
                if (jSimpleQueryForLong >= jq0Var.a) {
                    ijdVar2.m(1L, ne8.v, str);
                    return -1L;
                }
                Long lG = ijd.g(sQLiteDatabase, pr0Var);
                if (lG != null) {
                    jInsert = lG.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", pr0Var.a);
                    contentValues.put("priority", Integer.valueOf(grb.a(pr0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = pr0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i5 = jq0Var.e;
                byte[] bArr2 = xp4Var.b;
                boolean z = bArr2.length <= i5;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(iq0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(iq0Var.e));
                contentValues2.put("payload_encoding", xp4Var.a.a);
                contentValues2.put("code", iq0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", iq0Var.g);
                contentValues2.put("pseudonymous_id", iq0Var.h);
                contentValues2.put("experiment_ids_clear_blob", iq0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", iq0Var.j);
                ArrayList arrayList3 = iq0Var.k;
                if (arrayList3 == null) {
                    bArrArray = new byte[0];
                } else {
                    byte[][] bArr3 = (byte[][]) arrayList3.toArray(new byte[0][]);
                    int length = bArr3.length << 2;
                    int length2 = 0;
                    for (byte[] bArr4 : bArr3) {
                        length2 += bArr4.length;
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2 + length);
                    for (byte[] bArr5 : bArr3) {
                        byteBufferAllocate.putInt(bArr5.length);
                        byteBufferAllocate.put(bArr5);
                    }
                    bArrArray = byteBufferAllocate.array();
                }
                contentValues2.put("experiment_ids_encrypted_list_blob", bArrArray);
                contentValues2.put("pseudonymous_id_update_receiver_class_name", iq0Var.l);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i5));
                    for (int i6 = 1; i6 <= iCeil; i6++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i6 - 1) * i5, Math.min(i6 * i5, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i6));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(iq0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                ijd ijdVar3 = (ijd) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                pr0 pr0Var2 = (pr0) obj2;
                Cursor cursor = (Cursor) obj;
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(i3);
                    int i7 = cursor.getInt(7) != 0 ? i4 : i3;
                    hq0 hq0Var = new hq0();
                    hq0Var.i = new HashMap();
                    String string = cursor.getString(i4);
                    if (string == null) {
                        vbd.s("Null transportName");
                        return null;
                    }
                    hq0Var.a = string;
                    hq0Var.g = Long.valueOf(cursor.getLong(i2));
                    hq0Var.h = Long.valueOf(cursor.getLong(3));
                    if (i7 != 0) {
                        String string2 = cursor.getString(4);
                        hq0Var.f = new xp4(string2 == null ? ijd.x : new bq4(string2), cursor.getBlob(5));
                        ijdVar = ijdVar3;
                        arrayList = null;
                    } else {
                        String string3 = cursor.getString(4);
                        bq4 bq4Var = string3 == null ? ijd.x : new bq4(string3);
                        Cursor cursorQuery = ijdVar3.c().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList5 = new ArrayList();
                            int length3 = i3;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(i3);
                                arrayList5.add(blob);
                                length3 += blob.length;
                            }
                            byte[] bArr6 = new byte[length3];
                            int i8 = i3;
                            int length4 = i8;
                            arrayList = null;
                            while (i8 < arrayList5.size()) {
                                byte[] bArr7 = (byte[]) arrayList5.get(i8);
                                ijd ijdVar4 = ijdVar3;
                                int i9 = i8;
                                System.arraycopy(bArr7, 0, bArr6, length4, bArr7.length);
                                length4 += bArr7.length;
                                i8 = i9 + 1;
                                ijdVar3 = ijdVar4;
                            }
                            ijdVar = ijdVar3;
                            cursorQuery.close();
                            hq0Var.f = new xp4(bq4Var, bArr6);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        hq0Var.d = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        hq0Var.e = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        hq0Var.b = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        hq0Var.j = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        hq0Var.k = cursor.getBlob(11);
                    }
                    if (!cursor.isNull(12)) {
                        byte[] blob2 = cursor.getBlob(12);
                        if (blob2 == null || blob2.length == 0) {
                            arrayList2 = arrayList;
                        } else {
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(blob2);
                            arrayList2 = new ArrayList();
                            while (byteBufferWrap.hasRemaining() && (i = byteBufferWrap.getInt()) <= byteBufferWrap.remaining()) {
                                byte[] bArr8 = new byte[i];
                                byteBufferWrap.get(bArr8);
                                arrayList2.add(bArr8);
                            }
                        }
                        hq0Var.l = arrayList2;
                    }
                    if (!cursor.isNull(13)) {
                        hq0Var.c = cursor.getString(13);
                    }
                    arrayList4.add(new yq0(j, pr0Var2, hq0Var.b()));
                    i2 = i2;
                    ijdVar3 = ijdVar;
                    i3 = 0;
                    i4 = 1;
                }
                return null;
        }
    }

    @Override // defpackage.mx1
    public final Object b(lx1 lx1Var) {
        byte b = this.q;
        w74 w74Var = w74.q;
        Object obj = this.v;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 1:
                Executor executor = (Executor) obj3;
                String str = (String) obj2;
                et5 et5Var = (et5) obj;
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                n0 n0Var = new n0(atomicBoolean, (byte) 9);
                qad qadVar = lx1Var.c;
                if (qadVar != null) {
                    qadVar.a(n0Var, w74Var);
                }
                executor.execute(new dy1(atomicBoolean, lx1Var, et5Var, (byte) 4));
                return str;
            default:
                yb3 yb3Var = (yb3) obj3;
                lc3 lc3Var = (lc3) obj2;
                ut5 ut5Var = (ut5) obj;
                n0 n0Var2 = new n0((u97) yb3Var.R(akd.H), (byte) 10);
                qad qadVar2 = lx1Var.c;
                if (qadVar2 != null) {
                    qadVar2.a(n0Var2, w74Var);
                }
                return i53.A(bv3.a(yb3Var), null, lc3Var, new oy0((byte) 16, (ja3) null, (Object) ut5Var, (Object) lx1Var), 1);
        }
    }

    @Override // defpackage.zoa
    public final void d(Object obj) {
        gy0 gy0Var = (gy0) this.t;
        nfl nflVar = (nfl) this.u;
        te3 te3Var = (te3) this.v;
        try {
            u23 u23Var = (u23) nflVar.h();
            if (u23Var != null) {
                ((Executor) gy0Var.v).execute(new xh1(te3Var, ((pq6) gy0Var.u).v(u23Var), (byte) 15));
            }
        } catch (qe5 e) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e);
        }
    }

    @Override // defpackage.bvg
    public final Object f() {
        tq0 tq0Var = (tq0) this.t;
        ArrayList arrayList = (ArrayList) this.u;
        pr0 pr0Var = (pr0) this.v;
        ijd ijdVar = (ijd) tq0Var.c;
        ijdVar.getClass();
        if (arrayList.iterator().hasNext()) {
            String strConcat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(ijd.r(arrayList));
            SQLiteDatabase sQLiteDatabaseC = ijdVar.c();
            sQLiteDatabaseC.beginTransaction();
            try {
                sQLiteDatabaseC.compileStatement(strConcat).execute();
                Cursor cursorRawQuery = sQLiteDatabaseC.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        ijdVar.m(cursorRawQuery.getInt(0), ne8.x, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseC.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseC.setTransactionSuccessful();
                sQLiteDatabaseC.endTransaction();
            } catch (Throwable th2) {
                sQLiteDatabaseC.endTransaction();
                throw th2;
            }
        }
        ijdVar.i(new th8(((evg) tq0Var.g).c(), pr0Var));
        return null;
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        u23 u23Var;
        oe5 oe5Var = (oe5) this.t;
        nfl nflVar2 = (nfl) this.u;
        nfl nflVar3 = (nfl) this.v;
        if (!nflVar2.j() || nflVar2.h() == null) {
            return leg.l0(Boolean.FALSE);
        }
        u23 u23Var2 = (u23) nflVar2.h();
        return (nflVar3.j() && (u23Var = (u23) nflVar3.h()) != null && u23Var2.c.equals(u23Var.c)) ? leg.l0(Boolean.FALSE) : oe5Var.e.d(u23Var2).e(oe5Var.c, new me5(oe5Var));
    }
}
