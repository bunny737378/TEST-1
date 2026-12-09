package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c4l extends bbl implements grk {
    public static final vjk H = dq4.v();
    public final ve0 A;
    public final ve0 B;
    public final o3l C;
    public final z8a D;
    public final ve0 E;
    public final ve0 F;
    public final ve0 G;
    public final ve0 v;
    public final ve0 w;
    public final ve0 x;
    public final ve0 y;
    public final ve0 z;

    public c4l(sbl sblVar) {
        super(sblVar);
        this.v = new ve0(0);
        this.w = new ve0(0);
        this.x = new ve0(0);
        this.y = new ve0(0);
        this.z = new ve0(0);
        this.A = new ve0(0);
        this.E = new ve0(0);
        this.F = new ve0(0);
        this.G = new ve0(0);
        this.B = new ve0(0);
        this.C = new o3l(this);
        this.D = new z8a(this, (byte) 18);
    }

    public static final ve0 j0(s4l s4lVar) {
        ve0 ve0Var = new ve0(0);
        for (b5l b5lVar : s4lVar.x()) {
            ve0Var.put(b5lVar.t(), b5lVar.u());
        }
        return ve0Var;
    }

    public static final kzk k0(int i) {
        int i2 = i - 1;
        if (i2 == 1) {
            return kzk.t;
        }
        if (i2 == 2) {
            return kzk.u;
        }
        if (i2 == 3) {
            return kzk.v;
        }
        if (i2 != 4) {
            return null;
        }
        return kzk.w;
    }

    @Override // defpackage.grk
    public final String b(String str, String str2) {
        P();
        f0(str);
        Map map = (Map) this.v.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    public final izk e0(String str, kzk kzkVar) {
        P();
        f0(str);
        i4l i4lVarQ0 = q0(str);
        if (i4lVarQ0 != null) {
            for (r3l r3lVar : i4lVarQ0.y()) {
                if (k0(r3lVar.t()) == kzkVar) {
                    int iU = r3lVar.u() - 1;
                    if (iU == 1) {
                        return izk.w;
                    }
                    if (iU != 2) {
                        break;
                    }
                    return izk.v;
                }
            }
        }
        return izk.t;
    }

    public final void f0(String str) {
        b0();
        P();
        ual.m(str);
        ve0 ve0Var = this.A;
        if (ve0Var.get(str) == null) {
            wzk wzkVar = this.t.u;
            sbl.W(wzkVar);
            qzk qzkVarH0 = wzkVar.h0(str);
            ve0 ve0Var2 = this.G;
            ve0 ve0Var3 = this.F;
            ve0 ve0Var4 = this.E;
            ve0 ve0Var5 = this.v;
            if (qzkVarH0 == null) {
                ve0Var5.put(str, null);
                this.x.put(str, null);
                this.w.put(str, null);
                this.y.put(str, null);
                this.z.put(str, null);
                ve0Var.put(str, null);
                ve0Var4.put(str, null);
                ve0Var3.put(str, null);
                ve0Var2.put(str, null);
                this.B.put(str, null);
                return;
            }
            q4l q4lVar = (q4l) i0(str, (byte[]) qzkVarH0.t).k();
            g0(str, q4lVar);
            s4l s4lVar = (s4l) q4lVar.e();
            ve0Var5.put(str, j0(s4lVar));
            h0(str, s4lVar);
            q4lVar.c();
            ((s4l) q4lVar.t).R();
            ve0Var.put(str, (s4l) q4lVar.e());
            ve0Var4.put(str, ((s4l) q4lVar.t).G());
            ve0Var3.put(str, (String) qzkVarH0.u);
            ve0Var2.put(str, (String) qzkVarH0.v);
        }
    }

    public final void g0(String str, q4l q4lVar) {
        f4l f4lVar = (f4l) this.q;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ve0 ve0Var = new ve0(0);
        ve0 ve0Var2 = new ve0(0);
        ve0 ve0Var3 = new ve0(0);
        Iterator it = Collections.unmodifiableList(((s4l) q4lVar.t).F()).iterator();
        while (it.hasNext()) {
            hashSet.add(((l4l) it.next()).t());
        }
        arrayList.addAll(Collections.unmodifiableList(((s4l) q4lVar.t).L()));
        for (int i = 0; i < ((s4l) q4lVar.t).A(); i++) {
            n4l n4lVar = (n4l) ((s4l) q4lVar.t).B(i).k();
            if (n4lVar.h().isEmpty()) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.A.a("EventConfig contained null event name");
            } else {
                String strH = n4lVar.h();
                String strE0 = zsk.e0(n4lVar.h(), jn4.k, jn4.n);
                if (!TextUtils.isEmpty(strE0)) {
                    n4lVar.c();
                    ((o4l) n4lVar.t).A(strE0);
                    q4lVar.c();
                    ((s4l) q4lVar.t).P(i, (o4l) n4lVar.e());
                }
                if (((o4l) n4lVar.t).u() && ((o4l) n4lVar.t).v()) {
                    ve0Var.put(strH, Boolean.TRUE);
                }
                if (((o4l) n4lVar.t).w() && ((o4l) n4lVar.t).x()) {
                    ve0Var2.put(n4lVar.h(), Boolean.TRUE);
                }
                if (((o4l) n4lVar.t).y()) {
                    if (((o4l) n4lVar.t).z() < 2 || ((o4l) n4lVar.t).z() > 65535) {
                        k2l k2lVar2 = f4lVar.x;
                        f4l.m(k2lVar2);
                        k2lVar2.A.c(n4lVar.h(), Integer.valueOf(((o4l) n4lVar.t).z()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        ve0Var3.put(n4lVar.h(), Integer.valueOf(((o4l) n4lVar.t).z()));
                    }
                }
            }
        }
        this.w.put(str, hashSet);
        this.z.put(str, arrayList);
        this.x.put(str, ve0Var);
        this.y.put(str, ve0Var2);
        this.B.put(str, ve0Var3);
    }

    public final void h0(String str, s4l s4lVar) {
        if (s4lVar.E() == 0) {
            this.C.e(str);
            return;
        }
        f4l f4lVar = (f4l) this.q;
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.F.b("EES programs found", Integer.valueOf(s4lVar.E()));
        byte b = 0;
        o8l o8lVar = (o8l) s4lVar.D().get(0);
        try {
            u1l.b = ((Boolean) z0l.d1.a(null)).booleanValue();
            muk mukVar = new muk();
            ((HashMap) ((z8a) mukVar.a.d).t).put("internal.remoteConfig", new w3l(this, str, (byte) 2));
            ((HashMap) ((z8a) mukVar.a.d).t).put("internal.appMetadata", new w3l(this, str, b));
            ((HashMap) ((z8a) mukVar.a.d).t).put("internal.logger", new nr9(this, (byte) 2));
            mukVar.b(o8lVar);
            this.C.d(str, mukVar);
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.F.c(str, Integer.valueOf(o8lVar.u().u()), "EES program loaded for appId, activities");
            for (m8l m8lVar : o8lVar.u().t()) {
                k2l k2lVar3 = f4lVar.x;
                f4l.m(k2lVar3);
                k2lVar3.F.b("EES program activity", m8lVar.t());
            }
        } catch (pwk unused) {
            k2l k2lVar4 = ((f4l) this.q).x;
            f4l.m(k2lVar4);
            k2lVar4.x.b("Failed to load EES program. appId", str);
        }
    }

    public final s4l i0(String str, byte[] bArr) {
        f4l f4lVar = (f4l) this.q;
        if (bArr == null) {
            return s4l.N();
        }
        try {
            q4l q4lVar = (q4l) ybl.L0(s4l.M(), bArr);
            if (f4lVar.v.j0(null, z0l.c1)) {
                for (int i = 0; i < ((s4l) q4lVar.t).y(); i++) {
                    b5l b5lVarZ = ((s4l) q4lVar.t).z(i);
                    z4l z4lVar = (z4l) b5lVarZ.k();
                    vjk vjkVar = H;
                    String str2 = (String) vjkVar.x(b5lVarZ.t());
                    z4lVar.c();
                    ((b5l) z4lVar.t).v(str2);
                    String str3 = (String) vjkVar.x(b5lVarZ.u());
                    z4lVar.c();
                    ((b5l) z4lVar.t).w(str3);
                    b5l b5lVar = (b5l) z4lVar.e();
                    q4lVar.c();
                    ((s4l) q4lVar.t).O(i, b5lVar);
                }
            }
            s4l s4lVar = (s4l) q4lVar.e();
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.F.c(s4lVar.t() ? Long.valueOf(s4lVar.u()) : null, s4lVar.v() ? s4lVar.w() : null, "Parsed config. version, gmp_app_id");
            return s4lVar;
        } catch (RuntimeException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.A.c(k2l.d0(str), e, "Unable to merge remote config. appId");
            return s4l.N();
        } catch (vok e2) {
            k2l k2lVar3 = f4lVar.x;
            f4l.m(k2lVar3);
            k2lVar3.A.c(k2l.d0(str), e2, "Unable to merge remote config. appId");
            return s4l.N();
        }
    }

    public final s4l l0(String str) {
        b0();
        P();
        ual.m(str);
        f0(str);
        return (s4l) this.A.get(str);
    }

    public final void m0(String str, byte[] bArr, String str2, String str3) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        q4l q4lVar;
        byte[] bArrA;
        int i;
        int i2;
        boolean z;
        b0();
        P();
        ual.m(str);
        q4l q4lVar2 = (q4l) i0(str, bArr).k();
        g0(str, q4lVar2);
        h0(str, (s4l) q4lVar2.e());
        s4l s4lVar = (s4l) q4lVar2.e();
        ve0 ve0Var = this.A;
        ve0Var.put(str, s4lVar);
        this.E.put(str, ((s4l) q4lVar2.t).G());
        this.F.put(str, str2);
        this.G.put(str, str3);
        this.v.put(str, j0((s4l) q4lVar2.e()));
        sbl sblVar = this.t;
        wzk wzkVar = sblVar.u;
        sbl.W(wzkVar);
        ArrayList arrayList = new ArrayList(Collections.unmodifiableList(((s4l) q4lVar2.t).C()));
        f4l f4lVar = (f4l) wzkVar.q;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            p2l p2lVar = (p2l) ((r2l) arrayList.get(i3)).k();
            ve0 ve0Var2 = ve0Var;
            if (((r2l) p2lVar.t).z() != 0) {
                int i4 = 0;
                while (i4 < ((r2l) p2lVar.t).z()) {
                    t2l t2lVar = (t2l) ((r2l) p2lVar.t).A(i4).k();
                    t2l t2lVar2 = (t2l) t2lVar.clone();
                    sbl sblVar2 = sblVar;
                    q4l q4lVar3 = q4lVar2;
                    String strE0 = zsk.e0(((v2l) t2lVar.t).v(), jn4.k, jn4.n);
                    if (strE0 != null) {
                        t2lVar2.c();
                        ((v2l) t2lVar2.t).G(strE0);
                        z = true;
                    } else {
                        z = false;
                    }
                    int i5 = 0;
                    while (i5 < ((v2l) t2lVar.t).x()) {
                        a3l a3lVarY = ((v2l) t2lVar.t).y(i5);
                        boolean z2 = z;
                        t2l t2lVar3 = t2lVar;
                        String strE1 = zsk.e0(a3lVarY.A(), dbg.c, dbg.d);
                        if (strE1 != null) {
                            x2l x2lVar = (x2l) a3lVarY.k();
                            x2lVar.c();
                            ((a3l) x2lVar.t).C(strE1);
                            a3l a3lVar = (a3l) x2lVar.e();
                            t2lVar2.c();
                            ((v2l) t2lVar2.t).H(i5, a3lVar);
                            z = true;
                        } else {
                            z = z2;
                        }
                        i5++;
                        t2lVar = t2lVar3;
                    }
                    if (z) {
                        p2lVar.c();
                        ((r2l) p2lVar.t).C(i4, (v2l) t2lVar2.e());
                        arrayList.set(i3, (r2l) p2lVar.e());
                    }
                    i4++;
                    sblVar = sblVar2;
                    q4lVar2 = q4lVar3;
                }
            }
            q4l q4lVar4 = q4lVar2;
            sbl sblVar3 = sblVar;
            if (((r2l) p2lVar.t).w() != 0) {
                for (int i6 = 0; i6 < ((r2l) p2lVar.t).w(); i6++) {
                    i3l i3lVarX = ((r2l) p2lVar.t).x(i6);
                    String strE2 = zsk.e0(i3lVarX.v(), d26.f, d26.g);
                    if (strE2 != null) {
                        g3l g3lVar = (g3l) i3lVarX.k();
                        g3lVar.c();
                        ((i3l) g3lVar.t).C(strE2);
                        p2lVar.c();
                        ((r2l) p2lVar.t).B(i6, (i3l) g3lVar.e());
                        arrayList.set(i3, (r2l) p2lVar.e());
                    }
                }
            }
            i3++;
            ve0Var = ve0Var2;
            sblVar = sblVar3;
            q4lVar2 = q4lVar4;
        }
        q4l q4lVar5 = q4lVar2;
        ve0 ve0Var3 = ve0Var;
        sbl sblVar4 = sblVar;
        wzkVar.b0();
        wzkVar.P();
        ual.m(str);
        SQLiteDatabase sQLiteDatabaseS0 = wzkVar.S0();
        sQLiteDatabaseS0.beginTransaction();
        try {
            wzkVar.b0();
            wzkVar.P();
            ual.m(str);
            SQLiteDatabase sQLiteDatabaseS1 = wzkVar.S0();
            sQLiteDatabaseS1.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseS1.delete("event_filters", "app_id=?", new String[]{str});
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                int i8 = i7 + 1;
                r2l r2lVar = (r2l) arrayList.get(i7);
                wzkVar.b0();
                wzkVar.P();
                ual.m(str);
                ual.p(r2lVar);
                if (r2lVar.t()) {
                    int iU = r2lVar.u();
                    Iterator it = r2lVar.y().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            Iterator it2 = r2lVar.v().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    Iterator it3 = r2lVar.y().iterator();
                                    while (true) {
                                        boolean zHasNext = it3.hasNext();
                                        Iterator it4 = it3;
                                        String str4 = "filter_id";
                                        sQLiteDatabase = sQLiteDatabaseS0;
                                        i = size;
                                        String str5 = "app_id";
                                        if (!zHasNext) {
                                            i2 = i8;
                                            Iterator it5 = r2lVar.v().iterator();
                                            while (it5.hasNext()) {
                                                i3l i3lVar = (i3l) it5.next();
                                                wzkVar.b0();
                                                wzkVar.P();
                                                ual.m(str);
                                                ual.p(i3lVar);
                                                if (i3lVar.v().isEmpty()) {
                                                    k2l k2lVar = f4lVar.x;
                                                    f4l.m(k2lVar);
                                                    k2lVar.A.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", k2l.d0(str), Integer.valueOf(iU), String.valueOf(i3lVar.t() ? Integer.valueOf(i3lVar.u()) : null));
                                                } else {
                                                    byte[] bArrA2 = i3lVar.a();
                                                    Iterator it6 = it5;
                                                    ContentValues contentValues = new ContentValues();
                                                    contentValues.put(str5, str);
                                                    String str6 = str5;
                                                    contentValues.put("audience_id", Integer.valueOf(iU));
                                                    contentValues.put(str4, i3lVar.t() ? Integer.valueOf(i3lVar.u()) : null);
                                                    String str7 = str4;
                                                    contentValues.put("property_name", i3lVar.v());
                                                    contentValues.put("session_scoped", i3lVar.z() ? Boolean.valueOf(i3lVar.A()) : null);
                                                    contentValues.put("data", bArrA2);
                                                    try {
                                                        if (wzkVar.S0().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                            k2l k2lVar2 = f4lVar.x;
                                                            f4l.m(k2lVar2);
                                                            k2lVar2.x.b("Failed to insert property filter (got -1). appId", k2l.d0(str));
                                                        } else {
                                                            it5 = it6;
                                                            str5 = str6;
                                                            str4 = str7;
                                                        }
                                                    } catch (SQLiteException e) {
                                                        k2l k2lVar3 = f4lVar.x;
                                                        f4l.m(k2lVar3);
                                                        k2lVar3.x.c(k2l.d0(str), e, "Error storing property filter. appId");
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                        try {
                                            v2l v2lVar = (v2l) it4.next();
                                            wzkVar.b0();
                                            wzkVar.P();
                                            ual.m(str);
                                            ual.p(v2lVar);
                                            if (v2lVar.v().isEmpty()) {
                                                k2l k2lVar4 = f4lVar.x;
                                                f4l.m(k2lVar4);
                                                k2lVar4.A.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", k2l.d0(str), Integer.valueOf(iU), String.valueOf(v2lVar.t() ? Integer.valueOf(v2lVar.u()) : null));
                                                i2 = i8;
                                            } else {
                                                r2l r2lVar2 = r2lVar;
                                                byte[] bArrA3 = v2lVar.a();
                                                i2 = i8;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put("app_id", str);
                                                contentValues2.put("audience_id", Integer.valueOf(iU));
                                                contentValues2.put("filter_id", v2lVar.t() ? Integer.valueOf(v2lVar.u()) : null);
                                                contentValues2.put("event_name", v2lVar.v());
                                                contentValues2.put("session_scoped", v2lVar.D() ? Boolean.valueOf(v2lVar.E()) : null);
                                                contentValues2.put("data", bArrA3);
                                                try {
                                                    if (wzkVar.S0().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        k2l k2lVar5 = f4lVar.x;
                                                        f4l.m(k2lVar5);
                                                        k2lVar5.x.b("Failed to insert event filter (got -1). appId", k2l.d0(str));
                                                    }
                                                    it3 = it4;
                                                    sQLiteDatabaseS0 = sQLiteDatabase;
                                                    size = i;
                                                    r2lVar = r2lVar2;
                                                    i8 = i2;
                                                } catch (SQLiteException e2) {
                                                    k2l k2lVar6 = f4lVar.x;
                                                    f4l.m(k2lVar6);
                                                    k2lVar6.x.c(k2l.d0(str), e2, "Error storing event filter. appId");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        }
                                        wzkVar.b0();
                                        wzkVar.P();
                                        ual.m(str);
                                        SQLiteDatabase sQLiteDatabaseS2 = wzkVar.S0();
                                        sQLiteDatabaseS2.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iU)});
                                        sQLiteDatabaseS2.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iU)});
                                        break;
                                    }
                                    sQLiteDatabaseS0 = sQLiteDatabase;
                                    size = i;
                                    i7 = i2;
                                    break;
                                }
                                if (!((i3l) it2.next()).t()) {
                                    k2l k2lVar7 = f4lVar.x;
                                    f4l.m(k2lVar7);
                                    k2lVar7.A.c(k2l.d0(str), Integer.valueOf(iU), "Property filter with no ID. Audience definition ignored. appId, audienceId");
                                }
                            }
                        } else if (!((v2l) it.next()).t()) {
                            k2l k2lVar8 = f4lVar.x;
                            f4l.m(k2lVar8);
                            k2lVar8.A.c(k2l.d0(str), Integer.valueOf(iU), "Event filter with no ID. Audience definition ignored. appId, audienceId");
                        }
                    }
                } else {
                    k2l k2lVar9 = f4lVar.x;
                    f4l.m(k2lVar9);
                    k2lVar9.A.b("Audience with no ID. appId", k2l.d0(str));
                }
                i7 = i8;
            }
            sQLiteDatabase = sQLiteDatabaseS0;
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj = arrayList.get(i9);
                i9++;
                r2l r2lVar3 = (r2l) obj;
                arrayList2.add(r2lVar3.t() ? Integer.valueOf(r2lVar3.u()) : null);
            }
            ual.m(str);
            wzkVar.b0();
            wzkVar.P();
            SQLiteDatabase sQLiteDatabaseS3 = wzkVar.S0();
            try {
                long jU0 = wzkVar.u0("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(2000, f4lVar.v.h0(str, z0l.e0)));
                if (jU0 > iMax) {
                    ArrayList arrayList3 = new ArrayList();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= arrayList2.size()) {
                            String strJoin = TextUtils.join(",", arrayList3);
                            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
                            sb.append('(');
                            sb.append(strJoin);
                            sb.append(')');
                            String string = sb.toString();
                            StringBuilder sb2 = new StringBuilder(string.length() + 140);
                            sb2.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb2.append(string);
                            sb2.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseS3.delete("audience_filter_values", sb2.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList2.get(i10);
                        if (num == null) {
                            break;
                        }
                        arrayList3.add(Integer.toString(num.intValue()));
                        i10++;
                    }
                }
            } catch (SQLiteException e3) {
                k2l k2lVar10 = f4lVar.x;
                f4l.m(k2lVar10);
                k2lVar10.x.c(k2l.d0(str), e3, "Database error querying filters. appId");
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            try {
                q4lVar5.c();
                q4lVar = q4lVar5;
                try {
                    ((s4l) q4lVar.t).Q();
                    bArrA = ((s4l) q4lVar.e()).a();
                } catch (RuntimeException e4) {
                    e = e4;
                    k2l k2lVar11 = ((f4l) this.q).x;
                    f4l.m(k2lVar11);
                    k2lVar11.A.c(k2l.d0(str), e, "Unable to serialize reduced-size config. Storing full config instead. appId");
                    bArrA = bArr;
                }
            } catch (RuntimeException e5) {
                e = e5;
                q4lVar = q4lVar5;
            }
            wzk wzkVar2 = sblVar4.u;
            sbl.W(wzkVar2);
            f4l f4lVar2 = (f4l) wzkVar2.q;
            ual.m(str);
            wzkVar2.P();
            wzkVar2.b0();
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("remote_config", bArrA);
            contentValues3.put("config_last_modified_time", str2);
            contentValues3.put("e_tag", str3);
            try {
                if (wzkVar2.S0().update("apps", contentValues3, "app_id = ?", new String[]{str}) == 0) {
                    k2l k2lVar12 = f4lVar2.x;
                    f4l.m(k2lVar12);
                    k2lVar12.x.b("Failed to update remote config (got 0). appId", k2l.d0(str));
                }
            } catch (SQLiteException e6) {
                k2l k2lVar13 = f4lVar2.x;
                f4l.m(k2lVar13);
                k2lVar13.x.c(k2l.d0(str), e6, "Error storing remote config. appId");
            }
            q4lVar.c();
            ((s4l) q4lVar.t).R();
            ve0Var3.put(str, (s4l) q4lVar.e());
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = sQLiteDatabaseS0;
        }
    }

    public final boolean n0(String str, String str2) {
        Boolean bool;
        P();
        f0(str);
        if ("1".equals(b(str, "measurement.upload.blacklist_internal")) && gcl.G0(str2)) {
            return true;
        }
        if ("1".equals(b(str, "measurement.upload.blacklist_public")) && gcl.e1(str2)) {
            return true;
        }
        Map map = (Map) this.x.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean o0(String str, String str2) {
        Boolean bool;
        P();
        f0(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.y.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean p0(String str, kzk kzkVar) {
        P();
        f0(str);
        i4l i4lVarQ0 = q0(str);
        if (i4lVarQ0 == null) {
            return false;
        }
        for (r3l r3lVar : i4lVarQ0.t()) {
            if (kzkVar == k0(r3lVar.t())) {
                return r3lVar.u() == 2;
            }
        }
        return false;
    }

    public final i4l q0(String str) {
        P();
        f0(str);
        s4l s4lVarL0 = l0(str);
        if (s4lVarL0 == null || !s4lVarL0.H()) {
            return null;
        }
        return s4lVarL0.I();
    }

    @Override // defpackage.bbl
    public final void d0() {
    }
}
