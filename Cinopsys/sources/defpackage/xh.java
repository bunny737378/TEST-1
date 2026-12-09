package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class xh extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh(String str, fj3 fj3Var, et5 et5Var, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 15;
        this.x = str;
        this.y = fj3Var;
        this.z = et5Var;
        this.A = e4aVar;
    }

    private final Object A(Object obj) {
        zi8 zi8Var = (zi8) this.z;
        d28 d28Var = (d28) this.A;
        hc3 hc3Var = (hc3) this.y;
        d26.N(obj);
        Map map = (Map) this.x;
        ja3 ja3Var = null;
        if (!map.isEmpty()) {
            i53.A(hc3Var, null, null, new nq6((byte) 7, ja3Var, (Object) d28Var, (Object) map), 3);
        }
        if (!zi8Var.isEmpty()) {
            i53.A(hc3Var, null, null, new nq6((byte) 8, ja3Var, (Object) d28Var, (Object) zi8Var), 3);
        }
        return woi.a;
    }

    private final Object B(Object obj) {
        wv0 wv0Var = (wv0) this.A;
        t3a t3aVar = (t3a) this.y;
        d26.N(obj);
        ev6 ev6Var = (ev6) this.x;
        if (ev6Var.a()) {
            t3aVar.d(vc8.d(wv0Var));
        } else {
            qpb qpbVarD = vc8.d(wv0Var);
            String str = (ev6Var.a + 0.0f) + "," + (ev6Var.b + 0.0f) + "," + zsk.t(ev6Var.c, 1.0f, 4.0f);
            t3aVar.getClass();
            t3aVar.f(qpbVarD, str);
        }
        return woi.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object C(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.y;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM media_cache WHERE backend_id = ? AND media_type = ?");
        try {
            jjdVarF0.A(1, (String) this.x);
            jjdVarF0.A(2, hi2.j((wh9) this.A));
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "tvdb_id");
            int iP6 = dtk.p(jjdVarF0, "media_type");
            int iP7 = dtk.p(jjdVarF0, "title");
            int iP8 = dtk.p(jjdVarF0, "year");
            int iP9 = dtk.p(jjdVarF0, "overview");
            int iP10 = dtk.p(jjdVarF0, "network");
            int iP11 = dtk.p(jjdVarF0, "release_date");
            int iP12 = dtk.p(jjdVarF0, "first_aired");
            int iP13 = dtk.p(jjdVarF0, "poster_url");
            int iP14 = dtk.p(jjdVarF0, "fanart_url");
            int iP15 = dtk.p(jjdVarF0, "runtime");
            int iP16 = dtk.p(jjdVarF0, "genres");
            int iP17 = dtk.p(jjdVarF0, "certification");
            int iP18 = dtk.p(jjdVarF0, "poster_colors");
            int iP19 = dtk.p(jjdVarF0, "cached_at");
            int iP20 = dtk.p(jjdVarF0, "updated_at");
            Object rb9Var = null;
            if (jjdVarF0.Z()) {
                rb9Var = new rb9(jjdVarF0.getLong(iP), jjdVarF0.L(iP2), jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3)), jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5)), hi2.o(jjdVarF0.L(iP6)), jjdVarF0.isNull(iP7) ? null : jjdVarF0.L(iP7), jjdVarF0.isNull(iP8) ? null : new Integer((int) jjdVarF0.getLong(iP8)), jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9), jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10), jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11), jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12), jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13), jjdVarF0.isNull(iP14) ? null : jjdVarF0.L(iP14), jjdVarF0.isNull(iP15) ? null : new Integer((int) jjdVarF0.getLong(iP15)), jjdVarF0.isNull(iP16) ? null : jjdVarF0.L(iP16), jjdVarF0.isNull(iP17) ? null : jjdVarF0.L(iP17), jjdVarF0.isNull(iP18) ? null : jjdVarF0.L(iP18), jjdVarF0.getLong(iP19), jjdVarF0.getLong(iP20));
            }
            return rb9Var;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.y;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0((String) this.x);
        try {
            ((n9c) ((j27) this.z).u).j(jjdVarF0);
            int iO = dtk.o(jjdVarF0, "section");
            int iV = ual.v(jjdVarF0, "isMovie");
            int iV2 = ual.v(jjdVarF0, "backendId");
            int iV3 = ual.v(jjdVarF0, "confirmed");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                if (iO == -1) {
                    throw new IllegalStateException("Missing column 'section' for a NON-NULL value, column not found in result.");
                }
                String strL = jjdVarF0.L(iO);
                strL.getClass();
                de6 de6VarValueOf = de6.valueOf(strL);
                boolean z = false;
                boolean z2 = (iV == -1 || ((int) jjdVarF0.getLong(iV)) == 0) ? false : true;
                if (iV2 == -1) {
                    throw new IllegalStateException("Missing column 'backendId' for a NON-NULL value, column not found in result.");
                }
                String strL2 = jjdVarF0.L(iV2);
                if (iV3 != -1) {
                    z = ((int) jjdVarF0.getLong(iV3)) != 0;
                }
                arrayList.add(new um9(de6VarValueOf, z2, strL2, z));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object F(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.y;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0((String) this.x);
        try {
            Iterator it = ((List) this.z).iterator();
            int i = 1;
            while (it.hasNext()) {
                jjdVarF0.A(i, (String) it.next());
                i++;
            }
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "backend_id");
            int iP3 = dtk.p(jjdVarF0, "tmdb_id");
            int iP4 = dtk.p(jjdVarF0, "imdb_id");
            int iP5 = dtk.p(jjdVarF0, "slug");
            int iP6 = dtk.p(jjdVarF0, "title");
            int iP7 = dtk.p(jjdVarF0, "year");
            int iP8 = dtk.p(jjdVarF0, "watch_state");
            int iP9 = dtk.p(jjdVarF0, "user_rating");
            int iP10 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP11 = dtk.p(jjdVarF0, "watched_at");
            int iP12 = dtk.p(jjdVarF0, "watchlisted_at");
            int iP13 = dtk.p(jjdVarF0, "rated_at");
            int iP14 = dtk.p(jjdVarF0, "updated_at");
            int iP15 = dtk.p(jjdVarF0, "runtime");
            int iP16 = dtk.p(jjdVarF0, "rating");
            int iP17 = dtk.p(jjdVarF0, "release_date");
            int iP18 = dtk.p(jjdVarF0, "metadata_refreshed_at");
            int iP19 = dtk.p(jjdVarF0, "plays");
            int iP20 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
            int iP21 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                String strL3 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                String strL4 = jjdVarF0.L(iP6);
                Integer num2 = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                d3j d3jVarR = hi2.r(jjdVarF0.L(iP8));
                Integer num3 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                Double d = jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10));
                String strL5 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                String strL6 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                String strL7 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                long j2 = jjdVarF0.getLong(iP14);
                int i2 = iP15;
                Integer num4 = jjdVarF0.isNull(i2) ? null : new Integer((int) jjdVarF0.getLong(i2));
                int i3 = iP16;
                Double d2 = jjdVarF0.isNull(i3) ? null : new Double(jjdVarF0.getDouble(i3));
                int i4 = iP17;
                String strL8 = jjdVarF0.isNull(i4) ? null : jjdVarF0.L(i4);
                int i5 = iP18;
                int i6 = iP19;
                int i7 = iP20;
                int i8 = iP21;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new n0a(j, strL, num, strL2, strL3, strL4, num2, d3jVarR, num3, d, strL5, strL6, strL7, j2, num4, d2, strL8, jjdVarF0.isNull(i5) ? null : new Long(jjdVarF0.getLong(i5)), (int) jjdVarF0.getLong(i6), ((int) jjdVarF0.getLong(i7)) != 0, ((int) jjdVarF0.getLong(i8)) != 0));
                iP20 = i7;
                iP4 = iP4;
                iP17 = i4;
                iP18 = i5;
                iP21 = i8;
                arrayList = arrayList2;
                iP2 = iP2;
                iP3 = iP3;
                iP15 = i2;
                iP16 = i3;
                iP19 = i6;
                iP = iP;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object G(Object obj) {
        hc3 hc3Var = (hc3) this.y;
        d26.N(obj);
        ArrayList arrayList = (ArrayList) this.x;
        q8e q8eVar = (q8e) this.z;
        e2a e2aVar = (e2a) this.A;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            i53.A(hc3Var, null, null, new ji(q8eVar, e2aVar, (c2a) obj2, (ja3) null), 3);
        }
        return woi.a;
    }

    private final Object H(Object obj) {
        hc3 hc3Var = (hc3) this.y;
        d26.N(obj);
        e4a e4aVar = (e4a) this.A;
        List list = b5a.a;
        if (((Boolean) e4aVar.getValue()).booleanValue()) {
            e4aVar.setValue(Boolean.FALSE);
        } else {
            ArrayList arrayList = (ArrayList) this.x;
            qx3 qx3Var = (qx3) this.z;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                int i3 = i + 1;
                if (i < 0) {
                    bn1.b0();
                    throw null;
                }
                i53.A(hc3Var, null, null, new zw4(i, qx3Var, (do7) obj2, null), 3);
                i = i3;
            }
        }
        return woi.a;
    }

    private final Object I(Object obj) {
        wv0 wv0Var = (wv0) this.A;
        t3a t3aVar = (t3a) this.y;
        d26.N(obj);
        ev6 ev6Var = (ev6) this.x;
        if (ev6Var.a()) {
            t3aVar.d(pub.d(wv0Var));
        } else {
            qpb qpbVarD = pub.d(wv0Var);
            String str = (ev6Var.a + 0.0f) + "," + (ev6Var.b + 0.0f) + "," + zsk.t(ev6Var.c, 1.0f, 4.0f);
            t3aVar.getClass();
            t3aVar.f(qpbVarD, str);
        }
        return woi.a;
    }

    private final Object J(Object obj) {
        d26.N(obj);
        v58 v58Var = (v58) ql2.N0(((qx3) this.x).p(), (List) this.y);
        if (v58Var == null) {
            v58Var = v58.q;
        }
        e4a e4aVar = (e4a) this.A;
        float f = h9c.a;
        if (v58Var != ((lcc) e4aVar.getValue()).b0) {
            ((yec) this.z).B(new kzb(v58Var));
        }
        return woi.a;
    }

    private final Object K(Object obj) {
        d26.N(obj);
        itd itdVar = (itd) ql2.N0(((qx3) this.x).p(), (List) this.y);
        woi woiVar = woi.a;
        if (itdVar != null && itdVar != ((jtd) ((e4a) this.A).getValue()).j) {
            ((xtd) this.z).f(new xrd(itdVar));
        }
        return woiVar;
    }

    private final Object L(Object obj) {
        tje tjeVar = (tje) this.A;
        t3a t3aVar = (t3a) this.y;
        d26.N(obj);
        mje mjeVar = (mje) this.x;
        String str = mjeVar.a;
        if (str != null) {
            qpb qpbVar = gle.d;
            qpb qpbVar2 = new qpb(tjeVar.q.concat("_design"));
            t3aVar.getClass();
            t3aVar.f(qpbVar2, str);
        }
        String str2 = mjeVar.b;
        if (str2 != null) {
            qpb qpbVar3 = gle.d;
            qpb qpbVar4 = new qpb(tjeVar.q.concat("_format"));
            t3aVar.getClass();
            t3aVar.f(qpbVar4, str2);
        }
        String str3 = mjeVar.c;
        if (str3 != null) {
            qpb qpbVar5 = gle.d;
            qpb qpbVar6 = new qpb(tjeVar.q.concat("_theme"));
            t3aVar.getClass();
            t3aVar.f(qpbVar6, str3);
        }
        String str4 = mjeVar.d;
        if (str4 != null) {
            qpb qpbVar7 = gle.d;
            qpb qpbVar8 = new qpb(tjeVar.q.concat("_text"));
            t3aVar.getClass();
            t3aVar.f(qpbVar8, str4);
        }
        Boolean bool = mjeVar.e;
        if (bool != null) {
            qpb qpbVar9 = gle.d;
            qpb qpbVar10 = new qpb(tjeVar.q.concat("_rating"));
            t3aVar.getClass();
            t3aVar.f(qpbVar10, bool);
        }
        Boolean bool2 = mjeVar.f;
        if (bool2 != null) {
            qpb qpbVar11 = gle.d;
            qpb qpbVar12 = new qpb(tjeVar.q.concat("_other_ratings"));
            t3aVar.getClass();
            t3aVar.f(qpbVar12, bool2);
        }
        Boolean bool3 = mjeVar.g;
        if (bool3 != null) {
            qpb qpbVar13 = gle.d;
            qpb qpbVar14 = new qpb(tjeVar.q.concat("_watched_date"));
            t3aVar.getClass();
            t3aVar.f(qpbVar14, bool3);
        }
        Boolean bool4 = mjeVar.h;
        if (bool4 != null) {
            qpb qpbVar15 = gle.d;
            qpb qpbVar16 = new qpb(tjeVar.q.concat("_backdrop"));
            t3aVar.getClass();
            t3aVar.f(qpbVar16, bool4);
        }
        return woi.a;
    }

    private final Object M(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.y;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE shows SET aired_episodes = COALESCE(?, aired_episodes), status = COALESCE(?, status) WHERE backend_id = ?");
        try {
            Integer num = (Integer) this.z;
            if (num == null) {
                jjdVarF0.j(1);
            } else {
                jjdVarF0.e(1, num.intValue());
            }
            String str = (String) this.x;
            if (str == null) {
                jjdVarF0.j(2);
            } else {
                jjdVarF0.A(2, str);
            }
            jjdVarF0.A(3, (String) this.A);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object N(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.y;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("DELETE FROM social_relationships WHERE relationship_type = ? AND user_slug = ?");
        try {
            jjdVarF0.A(1, w0g.a((l2d) this.A));
            jjdVarF0.A(2, (String) this.x);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object z(Object obj) {
        Object value;
        d26.N(obj);
        String str = (String) this.x;
        if (str != null) {
            e4a e4aVar = (e4a) this.A;
            zk4 zk4Var = a18.a;
            e28 e28Var = ((d18) e4aVar.getValue()).a;
            if (str.equals(e28Var != null ? e28Var.a : null)) {
                n5g n5gVar = ((fj3) this.y).i;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 16777215)));
                ((et5) this.z).b();
            }
        }
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((xh) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((xh) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 5:
                return ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 7:
                return ((xh) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 8:
                return ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                ((xh) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 11:
                return ((xh) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 12:
                ((xh) v((ja3) obj2, (tu6) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 14:
                ((xh) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 15:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 16:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 17:
                ((xh) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 18:
                return ((xh) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 19:
                return ((xh) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 20:
                return ((xh) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 21:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 22:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 23:
                ((xh) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 24:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 25:
                ((xh) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 26:
                ((xh) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 27:
                ((xh) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 28:
                ((xh) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            default:
                ((xh) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                return new xh((Context) this.y, (String) this.x, (li) obj3, (e4a) obj2, ja3Var, (byte) 0);
            case 1:
                xh xhVar = new xh(obj3, obj2, (String) this.x, ja3Var, (byte) 1);
                xhVar.y = obj;
                return xhVar;
            case 2:
                return new xh((ze) this.y, (et5) this.x, (e4a) obj2, (d4b) obj3, ja3Var);
            case 3:
                xh xhVar2 = new xh(this.x, obj3, obj2, ja3Var, (byte) 3);
                xhVar2.y = obj;
                return xhVar2;
            case 4:
                xh xhVar3 = new xh(obj3, (String) this.x, obj2, ja3Var, (byte) 4);
                xhVar3.y = obj;
                return xhVar3;
            case 5:
                return new xh((List) this.y, (zd9) this.x, (y9h) obj3, (ea8) obj2, ja3Var, (byte) 5);
            case 6:
                return new xh((o54) this.y, (z9h) this.x, (Map) obj3, (Map) obj2, ja3Var, (byte) 6);
            case 7:
                xh xhVar4 = new xh(this.x, obj3, obj2, ja3Var, (byte) 7);
                xhVar4.y = obj;
                return xhVar4;
            case 8:
                return new xh((tq0) this.y, (String) this.x, (String) obj3, (ye4) obj2, ja3Var, (byte) 8);
            case 9:
                return new xh((c46) this.y, (String) this.x, (String) obj3, (Uri) obj2, ja3Var, (byte) 9);
            case 10:
                xh xhVar5 = new xh(this.x, obj3, obj2, ja3Var, (byte) 10);
                xhVar5.y = obj;
                return xhVar5;
            case 11:
                xh xhVar6 = new xh(this.x, obj3, obj2, ja3Var, (byte) 11);
                xhVar6.y = obj;
                return xhVar6;
            case 12:
                xh xhVar7 = new xh((et5) obj3, (Context) this.y, (Resources) obj2, ja3Var);
                xhVar7.x = obj;
                return xhVar7;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new xh((String) this.x, (e4a) obj2, (e4a) this.y, (e4a) obj3, ja3Var);
            case 14:
                xh xhVar8 = new xh(obj3, obj2, (String) this.x, ja3Var, (byte) 14);
                xhVar8.y = obj;
                return xhVar8;
            case 15:
                return new xh((String) this.x, (fj3) this.y, (et5) obj3, (e4a) obj2, ja3Var);
            case 16:
                xh xhVar9 = new xh(this.x, obj3, obj2, ja3Var, (byte) 16);
                xhVar9.y = obj;
                return xhVar9;
            case 17:
                xh xhVar10 = new xh(this.x, obj3, obj2, ja3Var, (byte) 17);
                xhVar10.y = obj;
                return xhVar10;
            case 18:
                xh xhVar11 = new xh(this.x, obj3, obj2, ja3Var, (byte) 18);
                xhVar11.y = obj;
                return xhVar11;
            case 19:
                xh xhVar12 = new xh(this.x, obj3, obj2, ja3Var, (byte) 19);
                xhVar12.y = obj;
                return xhVar12;
            case 20:
                xh xhVar13 = new xh(this.x, obj3, obj2, ja3Var, (byte) 20);
                xhVar13.y = obj;
                return xhVar13;
            case 21:
                xh xhVar14 = new xh(this.x, obj3, obj2, ja3Var, (byte) 21);
                xhVar14.y = obj;
                return xhVar14;
            case 22:
                xh xhVar15 = new xh((ArrayList) this.x, (e4a) obj2, (qx3) obj3, ja3Var);
                xhVar15.y = obj;
                return xhVar15;
            case 23:
                xh xhVar16 = new xh(this.x, obj3, obj2, ja3Var, (byte) 23);
                xhVar16.y = obj;
                return xhVar16;
            case 24:
                return new xh((List) this.y, (qx3) this.x, (yec) obj3, (e4a) obj2, ja3Var, (byte) 24);
            case 25:
                return new xh((List) this.y, (qx3) this.x, (xtd) obj3, (e4a) obj2, ja3Var, (byte) 25);
            case 26:
                xh xhVar17 = new xh(this.x, obj3, obj2, ja3Var, (byte) 26);
                xhVar17.y = obj;
                return xhVar17;
            case 27:
                xh xhVar18 = new xh(obj3, (String) this.x, obj2, ja3Var, (byte) 27);
                xhVar18.y = obj;
                return xhVar18;
            case 28:
                xh xhVar19 = new xh(obj3, obj2, (String) this.x, ja3Var, (byte) 28);
                xhVar19.y = obj;
                return xhVar19;
            default:
                xh xhVar20 = new xh(this.x, obj3, obj2, ja3Var, (byte) 29);
                xhVar20.y = obj;
                return xhVar20;
        }
    }

    /* JADX WARN: Code duplicated, block: B:212:0x052f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0532  */
    /* JADX WARN: Code duplicated, block: B:217:0x054e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0585  */
    /* JADX WARN: Code duplicated, block: B:230:0x05a1 A[LOOP:7: B:229:0x059f->B:230:0x05a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:233:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:234:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:237:0x05d1 A[LOOP:8: B:236:0x05cf->B:237:0x05d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:241:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:243:0x05ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:245:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:247:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:249:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:250:0x0603  */
    /* JADX WARN: Code duplicated, block: B:252:0x0606  */
    /* JADX WARN: Code duplicated, block: B:256:0x0627  */
    /* JADX WARN: Code duplicated, block: B:263:0x0662  */
    /* JADX WARN: Code duplicated, block: B:264:0x0666  */
    /* JADX WARN: Code duplicated, block: B:266:0x0669  */
    /* JADX WARN: Code duplicated, block: B:267:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:270:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:271:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:273:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:276:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:278:0x0705  */
    /* JADX WARN: Code duplicated, block: B:283:0x0734 A[LOOP:12: B:281:0x072e->B:283:0x0734, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:285:0x0748  */
    /* JADX WARN: Code duplicated, block: B:287:0x074d  */
    /* JADX WARN: Code duplicated, block: B:289:0x0771  */
    /* JADX WARN: Code duplicated, block: B:290:0x0773  */
    /* JADX WARN: Code duplicated, block: B:296:0x078e  */
    /* JADX WARN: Code duplicated, block: B:299:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:302:0x07bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:303:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:305:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:306:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:309:0x07db  */
    /* JADX WARN: Code duplicated, block: B:312:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:314:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:316:0x0800  */
    /* JADX WARN: Code duplicated, block: B:318:0x081d  */
    /* JADX WARN: Code duplicated, block: B:323:0x084d  */
    /* JADX WARN: Code duplicated, block: B:325:0x085d  */
    /* JADX WARN: Code duplicated, block: B:329:0x0875  */
    /* JADX WARN: Code duplicated, block: B:330:0x087a  */
    /* JADX WARN: Code duplicated, block: B:332:0x087e  */
    /* JADX WARN: Code duplicated, block: B:334:0x0897  */
    /* JADX WARN: Code duplicated, block: B:335:0x089e  */
    /* JADX WARN: Code duplicated, block: B:339:0x08be  */
    /* JADX WARN: Code duplicated, block: B:340:0x08c3 A[Catch: IllegalArgumentException -> 0x08df, ArithmeticException -> 0x08fb, TRY_LEAVE, TryCatch #13 {ArithmeticException -> 0x08fb, IllegalArgumentException -> 0x08df, blocks: (B:337:0x08ab, B:340:0x08c3), top: B:436:0x08ab }] */
    /* JADX WARN: Code duplicated, block: B:348:0x0917  */
    /* JADX WARN: Code duplicated, block: B:350:0x0920  */
    /* JADX WARN: Code duplicated, block: B:352:0x094a  */
    /* JADX WARN: Code duplicated, block: B:353:0x094e  */
    /* JADX WARN: Code duplicated, block: B:355:0x0951  */
    /* JADX WARN: Code duplicated, block: B:357:0x0966  */
    /* JADX WARN: Code duplicated, block: B:361:0x0986  */
    /* JADX WARN: Code duplicated, block: B:363:0x098a  */
    /* JADX WARN: Code duplicated, block: B:364:0x098f  */
    /* JADX WARN: Code duplicated, block: B:366:0x0992  */
    /* JADX WARN: Code duplicated, block: B:368:0x099e  */
    /* JADX WARN: Code duplicated, block: B:370:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:374:0x09c1 A[LOOP:18: B:373:0x09bf->B:374:0x09c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:376:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:380:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:389:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:450:0x0575 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:455:0x0594 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x0583 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:0x060d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x060d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x0719 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x0709 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x0790 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x0821 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:483:0x0868 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x085f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x097b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x0964 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x09b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:0x09fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x09e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x07e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x07d5 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x03a9, code lost:
    
        throw r0;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r31) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh(et5 et5Var, Context context, Resources resources, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 12;
        this.z = et5Var;
        this.y = context;
        this.A = resources;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = obj;
        this.z = obj2;
        this.A = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh(Object obj, Object obj2, Object obj3, Object obj4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.x = obj2;
        this.z = obj3;
        this.A = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh(Object obj, Object obj2, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.x = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh(Object obj, String str, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.x = str;
        this.A = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh(ze zeVar, et5 et5Var, e4a e4aVar, d4b d4bVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.y = zeVar;
        this.x = et5Var;
        this.A = e4aVar;
        this.z = d4bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh(String str, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 13;
        this.x = str;
        this.A = e4aVar;
        this.y = e4aVar2;
        this.z = e4aVar3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh(ArrayList arrayList, e4a e4aVar, qx3 qx3Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 22;
        this.x = arrayList;
        this.A = e4aVar;
        this.z = qx3Var;
    }
}
