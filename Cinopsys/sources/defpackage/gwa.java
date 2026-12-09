package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gwa {
    public long a;
    public Object b;
    public Object c;
    public final Object d;

    public gwa(DataInputStream dataInputStream, BufferedOutputStream bufferedOutputStream) {
        this.b = dataInputStream;
        this.c = bufferedOutputStream;
        this.d = new byte[65536];
    }

    public final void a(long j, byte[] bArr) throws IOException {
        byte[] bArr2 = (byte[]) this.d;
        BufferedOutputStream bufferedOutputStream = (BufferedOutputStream) this.c;
        bufferedOutputStream.write(10);
        LinkedHashMap linkedHashMap = hwa.a;
        bufferedOutputStream.write(hwa.a(Long.valueOf((j - this.a) + ((long) bArr.length))));
        bufferedOutputStream.write(bArr);
        long j2 = j - this.a;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, bArr2.length);
            ((DataInputStream) this.b).readFully(bArr2, 0, iMin);
            bufferedOutputStream.write(bArr2, 0, iMin);
            long j3 = iMin;
            this.a += j3;
            j2 -= j3;
        }
    }

    public final long b() throws IOException {
        long j;
        int i = 0;
        long j2 = 0;
        do {
            int i2 = ((DataInputStream) this.b).read();
            if (i2 < 0) {
                throw new EOFException();
            }
            j = this.a + 1;
            this.a = j;
            j2 |= ((long) (i2 & 127)) << i;
            if ((i2 & 128) == 0) {
                return j2;
            }
            i += 7;
        } while (i < 64);
        w46.h(tb2.m("varint too long at ", j));
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [mp4] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
    public final void c(long j) throws IOException {
        DataInputStream dataInputStream = (DataInputStream) this.b;
        BufferedOutputStream bufferedOutputStream = (BufferedOutputStream) this.c;
        while (this.a < j) {
            if (b() != 10) {
                w46.h(tb2.m("unexpected top-level field at ", this.a));
                return;
            }
            long jB = b();
            long j2 = this.a;
            long j3 = jB + j2;
            if (j2 == j3) {
                bufferedOutputStream.write(hwa.b(10, new byte[0]));
            } else {
                long jB2 = b();
                if (jB2 != 10) {
                    LinkedHashMap linkedHashMap = hwa.a;
                    a(j3, hwa.a(Long.valueOf(jB2)));
                } else {
                    long jB3 = b();
                    if (jB3 > 1024) {
                        LinkedHashMap linkedHashMap2 = hwa.a;
                        a(j3, ze0.b1(hwa.a(Long.valueOf(jB2)), hwa.a(Long.valueOf(jB3))));
                    } else {
                        int i = (int) jB3;
                        byte[] bArr = new byte[i];
                        dataInputStream.readFully(bArr);
                        this.a += (long) i;
                        Boolean bool = (Boolean) hwa.a.get(new String(bArr, g52.a));
                        if (bool != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            ?? arrayList = mp4.q;
                            if (zBooleanValue && this.a != j3 && b() == 18) {
                                b();
                                if (b() == 50) {
                                    long jB4 = this.a + b();
                                    arrayList = new ArrayList();
                                    while (true) {
                                        long j4 = this.a;
                                        if (j4 >= jB4 || j4 >= j3 || b() != 10) {
                                            break;
                                        }
                                        long jB5 = b();
                                        if (jB5 > 256) {
                                            d(jB5);
                                        } else {
                                            int i2 = (int) jB5;
                                            byte[] bArr2 = new byte[i2];
                                            dataInputStream.readFully(bArr2);
                                            long j5 = jB4;
                                            this.a += (long) i2;
                                            if (edg.E0(new String(bArr2, g52.a), "WETRAKR_UNPARK_EPOCH:", false)) {
                                                arrayList.add(bArr2);
                                            }
                                            jB4 = j5;
                                        }
                                    }
                                }
                            }
                            d(j3 - this.a);
                            if (!arrayList.isEmpty()) {
                                byte[] bArrB1 = new byte[0];
                                for (byte[] bArr3 : arrayList) {
                                    LinkedHashMap linkedHashMap3 = hwa.a;
                                    bArrB1 = ze0.b1(bArrB1, hwa.b(10, bArr3));
                                }
                                LinkedHashMap linkedHashMap4 = hwa.a;
                                bufferedOutputStream.write(hwa.b(10, ze0.b1(hwa.b(10, bArr), hwa.b(18, hwa.b(50, bArrB1)))));
                            }
                        } else {
                            LinkedHashMap linkedHashMap5 = hwa.a;
                            a(j3, ze0.b1(ze0.b1(hwa.a(Long.valueOf(jB2)), hwa.a(Long.valueOf(jB3))), bArr));
                        }
                    }
                }
            }
            long j6 = this.a;
            if (j6 != j3) {
                w46.h(tb2.m("entry overran at ", j6));
                return;
            }
        }
    }

    public final void d(long j) throws IOException {
        byte[] bArr = (byte[]) this.d;
        while (j > 0) {
            int iMin = (int) Math.min(j, bArr.length);
            ((DataInputStream) this.b).readFully(bArr, 0, iMin);
            long j2 = iMin;
            this.a += j2;
            j -= j2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x011f A[PHI: r7 r16 r17
      0x011f: PHI (r7v3 android.database.Cursor) = (r7v2 android.database.Cursor), (r7v5 android.database.Cursor) binds: [B:55:0x011d, B:42:0x00f3] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r16v7 n6l) = (r16v5 n6l), (r16v11 n6l) binds: [B:55:0x011d, B:42:0x00f3] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r17v4 long) = (r17v2 long), (r17v7 long) binds: [B:55:0x011d, B:42:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x01f8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x01f5: MOVE (r4 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:502), block:B:88:0x01f5 */
    public final n6l e(String str, n6l n6lVar) {
        Cursor cursor;
        n6l n6lVar2;
        long j;
        Cursor cursorRawQuery;
        Cursor cursor2;
        Pair pair;
        Object obj;
        Pair pair2;
        String strY = n6lVar.y();
        List listV = n6lVar.v();
        lmk lmkVar = (lmk) this.d;
        sbl sblVar = lmkVar.t;
        f4l f4lVar = (f4l) lmkVar.q;
        sblVar.l0();
        v6l v6lVarN0 = ybl.n0("_eid", n6lVar);
        Long l = (Long) (v6lVarN0 == null ? null : ybl.t0(v6lVarN0));
        if (l != null) {
            if (strY.equals("_ep")) {
                sblVar.l0();
                v6l v6lVarN1 = ybl.n0("_en", n6lVar);
                String str2 = (String) (v6lVarN1 == null ? null : ybl.t0(v6lVarN1));
                if (TextUtils.isEmpty(str2)) {
                    k2l k2lVar = f4lVar.x;
                    f4l.m(k2lVar);
                    k2lVar.y.b("Extra parameter without an event name. eventId", l);
                    return null;
                }
                if (((n6l) this.b) == null || ((Long) this.c) == null || l.longValue() != ((Long) this.c).longValue()) {
                    wzk wzkVar = sblVar.u;
                    sbl.W(wzkVar);
                    f4l f4lVar2 = (f4l) wzkVar.q;
                    wzkVar.P();
                    wzkVar.b0();
                    try {
                        try {
                            cursorRawQuery = wzkVar.S0().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, l.toString()});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    n6lVar2 = null;
                                    try {
                                        try {
                                            Pair pairCreate = Pair.create((n6l) ((k6l) ybl.L0(n6l.J(), cursorRawQuery.getBlob(0))).e(), Long.valueOf(cursorRawQuery.getLong(1)));
                                            cursorRawQuery.close();
                                            pair2 = pairCreate;
                                        } catch (IOException e) {
                                            k2l k2lVar2 = f4lVar2.x;
                                            f4l.m(k2lVar2);
                                            j = 0;
                                            try {
                                                k2lVar2.x.d("Failed to merge main event. appId, eventId", k2l.d0(str), l, e);
                                            } catch (SQLiteException e2) {
                                                e = e2;
                                                k2l k2lVar3 = f4lVar2.x;
                                                f4l.m(k2lVar3);
                                                k2lVar3.x.b("Error selecting main event", e);
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                pair = n6lVar2;
                                                if (pair != 0) {
                                                }
                                                k2l k2lVar4 = f4lVar.x;
                                                f4l.m(k2lVar4);
                                                k2lVar4.y.c(str2, l, "Extra parameter without existing main event. eventName, eventId");
                                                return n6lVar2;
                                            }
                                            cursorRawQuery.close();
                                            pair = n6lVar2;
                                        }
                                    } catch (SQLiteException e3) {
                                        e = e3;
                                        j = 0;
                                        k2l k2lVar5 = f4lVar2.x;
                                        f4l.m(k2lVar5);
                                        k2lVar5.x.b("Error selecting main event", e);
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        pair = n6lVar2;
                                    }
                                } else {
                                    k2l k2lVar6 = f4lVar2.x;
                                    f4l.m(k2lVar6);
                                    k2lVar6.F.a("Main event not found");
                                    cursorRawQuery.close();
                                    pair2 = null;
                                    n6lVar2 = null;
                                }
                                j = 0;
                                pair = pair2;
                            } catch (SQLiteException e4) {
                                e = e4;
                                n6lVar2 = null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursor2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e5) {
                        e = e5;
                        n6lVar2 = null;
                        j = 0;
                        cursorRawQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = null;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                    if (pair != 0 || (obj = pair.first) == null) {
                        k2l k2lVar7 = f4lVar.x;
                        f4l.m(k2lVar7);
                        k2lVar7.y.c(str2, l, "Extra parameter without existing main event. eventName, eventId");
                        return n6lVar2;
                    }
                    this.b = (n6l) obj;
                    this.a = ((Long) pair.second).longValue();
                    sblVar.l0();
                    v6l v6lVarN2 = ybl.n0("_eid", (n6l) this.b);
                    this.c = (Long) (v6lVarN2 == null ? n6lVar2 : ybl.t0(v6lVarN2));
                } else {
                    j = 0;
                }
                long j2 = this.a - 1;
                this.a = j2;
                if (j2 <= j) {
                    wzk wzkVar2 = sblVar.u;
                    sbl.W(wzkVar2);
                    f4l f4lVar3 = (f4l) wzkVar2.q;
                    wzkVar2.P();
                    k2l k2lVar8 = f4lVar3.x;
                    f4l.m(k2lVar8);
                    k2lVar8.F.b("Clearing complex main event info. appId", str);
                    try {
                        wzkVar2.S0().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                    } catch (SQLiteException e6) {
                        k2l k2lVar9 = f4lVar3.x;
                        f4l.m(k2lVar9);
                        k2lVar9.x.b("Error clearing complex main event", e6);
                    }
                } else {
                    wzk wzkVar3 = sblVar.u;
                    sbl.W(wzkVar3);
                    wzkVar3.G0(str, l, this.a, (n6l) this.b);
                }
                ArrayList arrayList = new ArrayList();
                for (v6l v6lVar : ((n6l) this.b).v()) {
                    sblVar.l0();
                    if (ybl.n0(v6lVar.u(), n6lVar) == null) {
                        arrayList.add(v6lVar);
                    }
                }
                if (arrayList.isEmpty()) {
                    k2l k2lVar10 = f4lVar.x;
                    f4l.m(k2lVar10);
                    k2lVar10.y.b("No unique parameters in main event. eventName", str2);
                } else {
                    arrayList.addAll(listV);
                    listV = arrayList;
                }
                strY = str2;
            } else {
                this.c = l;
                this.b = n6lVar;
                sblVar.l0();
                v6l v6lVarN3 = ybl.n0("_epc", n6lVar);
                Serializable serializableT0 = v6lVarN3 != null ? ybl.t0(v6lVarN3) : null;
                long jLongValue = ((Long) (serializableT0 != null ? serializableT0 : 0L)).longValue();
                this.a = jLongValue;
                if (jLongValue <= 0) {
                    k2l k2lVar11 = f4lVar.x;
                    f4l.m(k2lVar11);
                    k2lVar11.y.b("Complex event with zero extra param count. eventName", strY);
                } else {
                    wzk wzkVar4 = sblVar.u;
                    sbl.W(wzkVar4);
                    wzkVar4.G0(str, l, this.a, n6lVar);
                }
            }
        }
        k6l k6lVar = (k6l) n6lVar.k();
        k6lVar.o(strY);
        k6lVar.c();
        ((n6l) k6lVar.t).N();
        k6lVar.c();
        ((n6l) k6lVar.t).M(listV);
        return (n6l) k6lVar.e();
    }

    public /* synthetic */ gwa(lmk lmkVar) {
        this.d = lmkVar;
    }
}
