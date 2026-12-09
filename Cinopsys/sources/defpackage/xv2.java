package defpackage;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class xv2 implements n67 {
    public final /* synthetic */ byte q;
    public int t;
    public Object u;

    public xv2() {
        this.q = (byte) 5;
        this.u = new LinkedHashMap();
    }

    public static xv2 b(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                String name = xml.getName();
                name.getClass();
                byte b = 0;
                if (name.equals("gradient")) {
                    return new xv2(zr4.C(resources, xml, attributeSetAsAttributeSet, theme), b, b);
                }
                if (name.equals("selector")) {
                    return new xv2(null, jn2.b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor(), b);
                }
                throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    public static void d(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = e77.s(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() != 0) {
            Log.w("SupportSQLite", "deleting the database file: ".concat(str));
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e) {
                Log.w("SupportSQLite", "delete failed: ", e);
            }
        }
    }

    public final void a() {
        int i = this.t;
        this.t = i + 1;
        if (i >= 10) {
            this.t = 0;
            Iterator it = ((LinkedHashMap) this.u).values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                if (arrayList.size() <= 1) {
                    ozc ozcVar = (ozc) ql2.M0(arrayList);
                    if ((ozcVar != null ? (qt6) ozcVar.a.get() : null) == null) {
                        it.remove();
                    }
                } else {
                    int size = arrayList.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = i3 - i2;
                        if (((ozc) arrayList.get(i4)).a.get() == null) {
                            arrayList.remove(i4);
                            i2++;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        it.remove();
                    }
                }
            }
        }
    }

    @Override // defpackage.n67
    public final void c(char c) {
        e(this.t, 1);
        char[] cArr = (char[]) this.u;
        int i = this.t;
        this.t = i + 1;
        cArr[i] = c;
    }

    public final void e(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.u;
        if (cArr.length <= i3) {
            int i4 = i << 1;
            if (i3 < i4) {
                i3 = i4;
            }
            this.u = Arrays.copyOf(cArr, i3);
        }
    }

    @Override // defpackage.n67
    public final void f(String str) {
        byte b;
        str.getClass();
        e(this.t, str.length() + 2);
        char[] cArr = (char[]) this.u;
        int i = this.t;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            String[] strArr = ncg.a;
            if (c <= 31 || c == '\"' || c == '\\') {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    e(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr = ncg.b;
                    if (cCharAt >= bArr.length || (b = bArr[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) this.u)[i4] = cCharAt;
                        i4 = i6;
                    } else if (b == 1) {
                        String str2 = ncg.a[cCharAt];
                        str2.getClass();
                        e(i4, str2.length());
                        str2.getChars(0, str2.length(), (char[]) this.u, i4);
                        int length3 = str2.length() + i4;
                        this.t = length3;
                        i4 = length3;
                    } else {
                        char[] cArr2 = (char[]) this.u;
                        cArr2[i4] = '\\';
                        cArr2[i4 + 1] = (char) b;
                        i4 += 2;
                        this.t = i4;
                    }
                }
                e(i4, 1);
                ((char[]) this.u)[i4] = '\"';
                this.t = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        this.t = i3 + 1;
    }

    public final void g(int i, qj0 qj0Var) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            qj0 qj0Var2 = ((qj0[]) this.u)[i2];
            qj0Var2.getClass();
            if (e77.t(0L, qj0Var.g - qj0Var2.g) <= 0) {
                break;
            }
            qj0Var2.f = i;
            ((qj0[]) this.u)[i] = qj0Var2;
            i = i2;
        }
        ((qj0[]) this.u)[i] = qj0Var;
        qj0Var.f = i;
    }

    @Override // defpackage.n67
    public final void h(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        e(this.t, length);
        str.getChars(0, str.length(), (char[]) this.u, this.t);
        this.t += length;
    }

    public final void i(rr5 rr5Var) {
        bm2 bm2Var = (bm2) this.u;
        ogg oggVar = new ogg(rr5Var);
        zgd zgdVar = (zgd) bm2Var.u;
        jjd jjdVarF0 = oggVar.f0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (jjdVarF0.Z() && jjdVarF0.getLong(0) == 0) {
                z = true;
            }
            bv3.l(jjdVarF0, null);
            zgdVar.a(oggVar);
            if (!z) {
                hl hlVarG = zgdVar.g(oggVar);
                if (!hlVarG.b) {
                    vbd.n("Pre-packaged database has an invalid schema: ", hlVarG.c);
                    return;
                }
            }
            qt.u(oggVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            qt.u(oggVar, q7b.H(zgdVar.b));
            zgdVar.c(oggVar);
            Iterator it = ((List) bm2Var.v).iterator();
            while (it.hasNext()) {
                ((qgd) it.next()).getClass();
                if (oggVar instanceof ogg) {
                    oggVar.q.getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public final void j(rr5 rr5Var) throws Throwable {
        Object acdVar;
        bm2 bm2Var = (bm2) this.u;
        ogg oggVar = new ogg(rr5Var);
        zgd zgdVar = (zgd) bm2Var.u;
        jjd jjdVarF0 = oggVar.f0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = jjdVarF0.Z() && jjdVarF0.getLong(0) != 0;
            bv3.l(jjdVarF0, null);
            if (z) {
                jjd jjdVarF1 = oggVar.f0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strL = jjdVarF1.Z() ? jjdVarF1.L(0) : null;
                    bv3.l(jjdVarF1, null);
                    if (!zgdVar.b.equals(strL) && !zgdVar.c.equals(strL)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + zgdVar.b + ", found: " + strL).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        bv3.l(jjdVarF1, th);
                        throw th2;
                    }
                }
            } else {
                qt.u(oggVar, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    hl hlVarG = zgdVar.g(oggVar);
                    if (!hlVarG.b) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + hlVarG.c).toString());
                    }
                    zgdVar.e(oggVar);
                    qt.u(oggVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    qt.u(oggVar, q7b.H(zgdVar.b));
                    acdVar = woi.a;
                    if (!(acdVar instanceof acd)) {
                        qt.u(oggVar, "END TRANSACTION");
                    }
                    Throwable thA = dcd.a(acdVar);
                    if (thA != null) {
                        qt.u(oggVar, "ROLLBACK TRANSACTION");
                        throw thA;
                    }
                } catch (Throwable th3) {
                    acdVar = new acd(th3);
                }
            }
            zgdVar.d(oggVar);
            for (qgd qgdVar : (List) bm2Var.v) {
                qgdVar.getClass();
                if (oggVar instanceof ogg) {
                    qgdVar.a(oggVar.q);
                }
            }
            bm2Var.x = rr5Var;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                bv3.l(jjdVarF0, th4);
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[LOOP:4: B:9:0x0030->B:113:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    public final void k(rr5 rr5Var, int i, int i2) {
        k3b k3bVar;
        Iterable iterable;
        Iterator it;
        boolean z;
        int iIntValue;
        bm2 bm2Var = (bm2) this.u;
        ogg oggVar = new ogg(rr5Var);
        zgd zgdVar = (zgd) bm2Var.u;
        up3 up3Var = (up3) bm2Var.t;
        LinkedHashMap linkedHashMap = up3Var.d.a;
        if (i == i2) {
            iterable = mp4.q;
        } else {
            boolean z2 = i2 > i;
            ArrayList arrayList = new ArrayList();
            int i3 = i;
            while (true) {
                if (z2) {
                    if (i3 < i2) {
                        TreeMap treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                        if (treeMap != null) {
                            k3bVar = new k3b(treeMap, treeMap.descendingKeySet());
                        } else {
                            k3bVar = null;
                        }
                        if (k3bVar != null) {
                            Map map = (Map) k3bVar.q;
                            it = ((Iterable) k3bVar.t).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                iIntValue = ((Number) it.next()).intValue();
                                if (!z2) {
                                    if (i2 <= iIntValue && iIntValue < i3) {
                                        Object obj = map.get(Integer.valueOf(iIntValue));
                                        obj.getClass();
                                        arrayList.add(obj);
                                        z = true;
                                        i3 = iIntValue;
                                        break;
                                        break;
                                    }
                                } else if (i3 + 1 <= iIntValue && iIntValue <= i2) {
                                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                                    obj2.getClass();
                                    arrayList.add(obj2);
                                    z = true;
                                    i3 = iIntValue;
                                    break;
                                }
                            }
                            if (!z) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                } else if (i3 > i2) {
                    TreeMap treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                    if (treeMap2 == null) {
                        k3bVar = null;
                    } else {
                        k3bVar = new k3b(treeMap2, treeMap2.keySet());
                    }
                    if (k3bVar != null) {
                        Map map2 = (Map) k3bVar.q;
                        it = ((Iterable) k3bVar.t).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z = false;
                                break;
                                break;
                            }
                            iIntValue = ((Number) it.next()).intValue();
                            if (!z2) {
                                if (i3 + 1 <= iIntValue) {
                                    continue;
                                }
                            } else if (i2 <= iIntValue) {
                                continue;
                            }
                        }
                        if (!z) {
                        }
                    }
                    iterable = null;
                } else {
                    iterable = arrayList;
                }
            }
        }
        if (iterable != null) {
            zgdVar.f(oggVar);
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                ((bm9) it2.next()).b(oggVar);
            }
            hl hlVarG = zgdVar.g(oggVar);
            if (!hlVarG.b) {
                vbd.n("Migration didn't properly handle: ", hlVarG.c);
                return;
            }
            zgdVar.e(oggVar);
            qt.u(oggVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            qt.u(oggVar, q7b.H(zgdVar.b));
            return;
        }
        if (bn1.M(up3Var, i, i2)) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (up3Var.o) {
            jjd jjdVarF0 = oggVar.f0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                pw7 pw7VarW = bn1.w();
                while (jjdVarF0.Z()) {
                    String strL = jjdVarF0.L(0);
                    if (!edg.E0(strL, "sqlite_", false) && !strL.equals("android_metadata")) {
                        pw7VarW.add(new k3b(strL, Boolean.valueOf(e77.i(jjdVarF0.L(1), "view"))));
                    }
                }
                pw7 pw7VarN = bn1.n(pw7VarW);
                bv3.l(jjdVarF0, null);
                ListIterator listIterator = pw7VarN.listIterator(0);
                while (true) {
                    ow7 ow7Var = (ow7) listIterator;
                    if (!ow7Var.hasNext()) {
                        break;
                    }
                    k3b k3bVar2 = (k3b) ow7Var.next();
                    String str = (String) k3bVar2.q;
                    if (((Boolean) k3bVar2.t).booleanValue()) {
                        qt.u(oggVar, "DROP VIEW IF EXISTS " + str);
                    } else {
                        qt.u(oggVar, "DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    bv3.l(jjdVarF0, th);
                    throw th2;
                }
            }
        } else {
            zgdVar.b(oggVar);
        }
        Iterator it3 = ((List) bm2Var.v).iterator();
        while (it3.hasNext()) {
            ((qgd) it3.next()).getClass();
            if (oggVar instanceof ogg) {
                oggVar.q.getClass();
            }
        }
        zgdVar.a(oggVar);
    }

    public final void l(qj0 qj0Var) {
        qj0 qj0Var2;
        int i = qj0Var.f;
        if (i == -1) {
            ds.i("Failed requirement.");
            return;
        }
        int i2 = this.t;
        qj0 qj0Var3 = ((qj0[]) this.u)[i2];
        qj0Var3.getClass();
        qj0Var.f = -1;
        ((qj0[]) this.u)[i2] = null;
        this.t = i2 - 1;
        if (qj0Var == qj0Var3) {
            return;
        }
        int iT = e77.t(0L, qj0Var3.g - qj0Var.g);
        if (iT == 0) {
            ((qj0[]) this.u)[i] = qj0Var3;
            qj0Var3.f = i;
            return;
        }
        if (iT >= 0) {
            g(i, qj0Var3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.t;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                qj0Var2 = ((qj0[]) this.u)[i3];
                qj0Var2.getClass();
            } else {
                qj0Var2 = ((qj0[]) this.u)[i3];
                qj0Var2.getClass();
                qj0 qj0Var4 = ((qj0[]) this.u)[i4];
                qj0Var4.getClass();
                if (e77.t(0L, qj0Var4.g - qj0Var2.g) >= 0) {
                    qj0Var2 = qj0Var4;
                }
            }
            if (e77.t(0L, qj0Var2.g - qj0Var3.g) <= 0) {
                break;
            }
            int i6 = qj0Var2.f;
            qj0Var2.f = i;
            ((qj0[]) this.u)[i] = qj0Var2;
            i = i6;
        }
        ((qj0[]) this.u)[i] = qj0Var3;
        qj0Var3.f = i;
    }

    public final void m(hj9 hj9Var, qt6 qt6Var, Map map, long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.u;
        Object arrayList = linkedHashMap.get(hj9Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(hj9Var, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        ozc ozcVar = new ozc(new WeakReference(qt6Var), map, j);
        if (arrayList2.isEmpty()) {
            arrayList2.add(ozcVar);
        } else {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ozc ozcVar2 = (ozc) arrayList2.get(i);
                if (j >= ozcVar2.c) {
                    if (ozcVar2.a.get() == qt6Var) {
                        arrayList2.set(i, ozcVar);
                        break;
                    } else {
                        arrayList2.add(i, ozcVar);
                        break;
                    }
                }
            }
        }
        a();
    }

    public final String toString() {
        switch (this.q) {
            case 8:
                return new String((char[]) this.u, 0, this.t);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.n67
    public final void writeLong(long j) {
        h(String.valueOf(j));
    }

    public /* synthetic */ xv2(Object obj, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
    }

    public xv2(int i, List list) {
        this.q = (byte) 2;
        this.t = i;
        this.u = list;
    }

    public /* synthetic */ xv2(byte b) {
        this.q = b;
    }

    public xv2(bm2 bm2Var, int i) {
        this.q = (byte) 6;
        this.u = bm2Var;
        this.q = (byte) 6;
        this.t = i;
    }

    public xv2(ArrayList arrayList) {
        this.q = (byte) 7;
        this.u = arrayList;
    }
}
