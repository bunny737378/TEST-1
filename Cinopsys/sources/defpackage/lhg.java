package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class lhg extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lhg(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.x = obj;
        this.y = obj2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((lhg) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((lhg) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((lhg) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((lhg) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((lhg) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 5:
                ((lhg) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 6:
                return ((lhg) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                return ((lhg) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                ((lhg) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 9:
                ((lhg) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 10:
                return ((lhg) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                ((lhg) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            default:
                return ((lhg) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                return new lhg((byte) 0, ja3Var, (oh1) this.x, (e4a) obj2);
            case 1:
                return new lhg((byte) 1, ja3Var, (eu0) this.x, (kb9) obj2);
            case 2:
                return new lhg((byte) 2, ja3Var, (xjg) this.x, (gt5) obj2);
            case 3:
                return new lhg((byte) 3, ja3Var, (bch) this.x, (e4a) obj2);
            case 4:
                lhg lhgVar = new lhg((ws3) obj2, ja3Var, (byte) 4);
                lhgVar.x = obj;
                return lhgVar;
            case 5:
                lhg lhgVar2 = new lhg((tl9) obj2, ja3Var, (byte) 5);
                lhgVar2.x = obj;
                return lhgVar2;
            case 6:
                lhg lhgVar3 = new lhg((utg) obj2, ja3Var, (byte) 6);
                lhgVar3.x = obj;
                return lhgVar3;
            case 7:
                lhg lhgVar4 = new lhg((s3h) obj2, ja3Var, (byte) 7);
                lhgVar4.x = obj;
                return lhgVar4;
            case 8:
                lhg lhgVar5 = new lhg((j7a) obj2, ja3Var, (byte) 8);
                lhgVar5.x = obj;
                return lhgVar5;
            case 9:
                lhg lhgVar6 = new lhg((q6h) obj2, ja3Var, (byte) 9);
                lhgVar6.x = obj;
                return lhgVar6;
            case 10:
                return new lhg((byte) 10, ja3Var, (List) this.x, (String) obj2);
            case 11:
                return new lhg((byte) 11, ja3Var, (mpi) this.x, (m9) obj2);
            default:
                lhg lhgVar7 = new lhg((w1j) obj2, ja3Var, (byte) 12);
                lhgVar7.x = obj;
                return lhgVar7;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bch bchVar;
        ArrayList arrayList;
        String strConcat;
        String str;
        byte b = this.w;
        byte b2 = 1;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                d26.N(obj);
                oh1 oh1Var = (oh1) this.x;
                if (oh1Var != null) {
                    Set set = mhg.a;
                    ((e4a) obj2).setValue(oh1Var);
                }
                return woiVar;
            case 1:
                d26.N(obj);
                if (!((eu0) this.x).a()) {
                    ((kb9) obj2).a(0.0f);
                }
                return woiVar;
            case 2:
                d26.N(obj);
                xjg xjgVar = (xjg) this.x;
                yjg yjgVar = (yjg) xjgVar.a.h.getValue();
                yjg yjgVar2 = yjg.u;
                if (yjgVar != yjgVar2) {
                    gt5 gt5Var = (gt5) obj2;
                    b4b b4bVar = xjgVar.a.j;
                    if (b4bVar.h() != 0.0f && !Float.isNaN(b4bVar.h())) {
                        yjgVar2 = b4bVar.h() > 0.0f ? yjg.q : yjg.t;
                    }
                    gt5Var.j(yjgVar2);
                }
                return woiVar;
            case 3:
                d26.N(obj);
                ArrayList arrayList2 = qkg.a;
                if (((Boolean) ((e4a) obj2).getValue()).booleanValue() && (bchVar = (bch) this.x) != null) {
                    bchVar.d(g85.O);
                }
                return woiVar;
            case 4:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(zsg.q, ((ws3) obj2).q);
                return woiVar;
            case 5:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                t3aVar2.e(zsg.r, ((tl9) obj2).q);
                return woiVar;
            case 6:
                utg utgVar = (utg) obj2;
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM sync_queue WHERE operation_type = 'REMOVE_HISTORY_ENTRY' AND last_error = ? ORDER BY id");
                try {
                    jjdVarF0.A(1, "error_wetrakr_waiting_for_play");
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "operation_type");
                    int iP3 = dtk.p(jjdVarF0, "media_type");
                    int iP4 = dtk.p(jjdVarF0, "backend_id");
                    int iP5 = dtk.p(jjdVarF0, "season_number");
                    int iP6 = dtk.p(jjdVarF0, "episode_number");
                    int iP7 = dtk.p(jjdVarF0, "payload");
                    int iP8 = dtk.p(jjdVarF0, "rated_at");
                    int iP9 = dtk.p(jjdVarF0, "listed_at");
                    int iP10 = dtk.p(jjdVarF0, "watched_at");
                    int iP11 = dtk.p(jjdVarF0, "created_at");
                    int iP12 = dtk.p(jjdVarF0, "retry_count");
                    int iP13 = dtk.p(jjdVarF0, "last_error");
                    int iP14 = dtk.p(jjdVarF0, "hidden_section");
                    int iP15 = dtk.p(jjdVarF0, "note_text");
                    int iP16 = dtk.p(jjdVarF0, "backend_note_id");
                    int iP17 = dtk.p(jjdVarF0, "owner_slug");
                    int iP18 = dtk.p(jjdVarF0, "is_rewatch");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF0.Z()) {
                        long j = jjdVarF0.getLong(iP);
                        String strL = jjdVarF0.L(iP2);
                        int i = iP;
                        hi2 hi2Var = utgVar.c;
                        rmg rmgVarQ = hi2.q(strL);
                        wh9 wh9VarO = hi2.o(jjdVarF0.L(iP3));
                        String strL2 = jjdVarF0.L(iP4);
                        Integer num = jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5));
                        Integer num2 = jjdVarF0.isNull(iP6) ? null : new Integer((int) jjdVarF0.getLong(iP6));
                        String strL3 = jjdVarF0.isNull(iP7) ? null : jjdVarF0.L(iP7);
                        String strL4 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                        String strL5 = jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9);
                        String strL6 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                        long j2 = jjdVarF0.getLong(iP11);
                        int i2 = (int) jjdVarF0.getLong(iP12);
                        String strL7 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                        int i3 = iP14;
                        String strL8 = jjdVarF0.isNull(i3) ? null : jjdVarF0.L(i3);
                        int i4 = iP2;
                        int i5 = iP15;
                        String strL9 = jjdVarF0.isNull(i5) ? null : jjdVarF0.L(i5);
                        iP15 = i5;
                        int i6 = iP16;
                        String strL10 = jjdVarF0.isNull(i6) ? null : jjdVarF0.L(i6);
                        iP16 = i6;
                        iP17 = iP17;
                        String strL11 = jjdVarF0.isNull(iP17) ? null : jjdVarF0.L(iP17);
                        int i7 = iP18;
                        int i8 = iP6;
                        arrayList3.add(new vtg(j, rmgVarQ, wh9VarO, strL2, num, num2, strL3, strL4, strL5, strL6, j2, i2, strL7, strL8, strL9, strL10, strL11, ((int) jjdVarF0.getLong(i7)) != 0));
                        iP2 = i4;
                        iP14 = i3;
                        iP6 = i8;
                        iP4 = iP4;
                        iP11 = iP11;
                        iP18 = i7;
                        iP = i;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF0.close();
                }
            case 7:
                hc3 hc3Var = (hc3) this.x;
                d26.N(obj);
                s3h s3hVar = (s3h) obj2;
                ja3 ja3Var = null;
                i53.A(hc3Var, null, null, new g1h(s3hVar, ja3Var, b2), 3);
                return i53.A(hc3Var, null, null, new g1h(s3hVar, ja3Var, (byte) 2), 3);
            case 8:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                t3aVar3.e(l7h.j, ((j7a) obj2).q);
                return woiVar;
            case 9:
                t3a t3aVar4 = (t3a) this.x;
                d26.N(obj);
                t3aVar4.e(l7h.h, ((q6h) obj2).q);
                return woiVar;
            case 10:
                d26.N(obj);
                List<p8i> list = (List) this.x;
                String str2 = (String) obj2;
                ArrayList arrayList4 = new ArrayList(rl2.t0(list, 10));
                for (p8i p8iVar : list) {
                    int i9 = p8iVar.a;
                    bzh bzhVar = p8iVar.m;
                    Integer num3 = p8iVar.e;
                    String strB = bzhVar != null ? bzhVar.b() : null;
                    String str3 = p8iVar.g;
                    Integer num4 = p8iVar.f;
                    gu3 gu3Var = gu3.a;
                    ea8 ea8VarA = gu3.a(p8iVar.i, str2);
                    List list2 = p8iVar.n;
                    if (list2 != null) {
                        ArrayList arrayList5 = new ArrayList(rl2.t0(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList5.add(e77.Z((zwh) it.next(), str2));
                        }
                        arrayList = arrayList5;
                    } else {
                        arrayList = null;
                    }
                    String strValueOf = String.valueOf(p8iVar.b.a);
                    Double d = p8iVar.c;
                    String str4 = p8iVar.h;
                    if (bzhVar != null) {
                        List list3 = bzhVar.e;
                        strConcat = (list3 == null || (str = (String) ql2.M0(list3)) == null) ? null : "https://".concat(str);
                    } else {
                        strConcat = null;
                    }
                    arrayList4.add(new d0e(i9, num3, strB, str3, num4, ea8VarA, arrayList, strValueOf, d, str4, strConcat));
                }
                return arrayList4;
            case 11:
                d26.N(obj);
                mpi mpiVar = (mpi) this.x;
                m9 m9Var = (m9) obj2;
                s6 s6Var = m9Var.a;
                if (mpiVar.g.getAndSet(m9Var) != m9Var) {
                    mpiVar.a.b(new mo(s6Var.name(), x71.a(s6Var, m9Var.c).name()));
                }
                return woiVar;
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM watch_history");
                try {
                    int iP19 = dtk.p(jjdVarF1, "id");
                    int iP20 = dtk.p(jjdVarF1, "backend_history_id");
                    int iP21 = dtk.p(jjdVarF1, "watched_at");
                    int iP22 = dtk.p(jjdVarF1, "media_action");
                    int iP23 = dtk.p(jjdVarF1, "media_type");
                    int iP24 = dtk.p(jjdVarF1, "media_backend_id");
                    int iP25 = dtk.p(jjdVarF1, "media_tmdb_id");
                    int iP26 = dtk.p(jjdVarF1, "media_title");
                    int iP27 = dtk.p(jjdVarF1, "media_year");
                    int iP28 = dtk.p(jjdVarF1, "show_backend_id");
                    int iP29 = dtk.p(jjdVarF1, "show_title");
                    int iP30 = dtk.p(jjdVarF1, "season_number");
                    int iP31 = dtk.p(jjdVarF1, "episode_number");
                    int iP32 = dtk.p(jjdVarF1, "runtime");
                    int iP33 = dtk.p(jjdVarF1, "still_url");
                    int iP34 = dtk.p(jjdVarF1, "show_tmdb_id");
                    int iP35 = dtk.p(jjdVarF1, "watched_hour");
                    int iP36 = dtk.p(jjdVarF1, "watched_day_of_week");
                    int iP37 = dtk.p(jjdVarF1, "created_at");
                    int iP38 = dtk.p(jjdVarF1, "provenance");
                    int iP39 = dtk.p(jjdVarF1, "kind");
                    int iP40 = dtk.p(jjdVarF1, "seed_attempts");
                    int iP41 = dtk.p(jjdVarF1, "last_seed_at");
                    int iP42 = dtk.p(jjdVarF1, "pushed_at");
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j3 = jjdVarF1.getLong(iP19);
                        String strL12 = jjdVarF1.L(iP20);
                        String strL13 = jjdVarF1.L(iP21);
                        String strL14 = jjdVarF1.L(iP22);
                        String strL15 = jjdVarF1.L(iP23);
                        String strL16 = jjdVarF1.L(iP24);
                        Integer num5 = jjdVarF1.isNull(iP25) ? null : new Integer((int) jjdVarF1.getLong(iP25));
                        String strL17 = jjdVarF1.isNull(iP26) ? null : jjdVarF1.L(iP26);
                        Integer num6 = jjdVarF1.isNull(iP27) ? null : new Integer((int) jjdVarF1.getLong(iP27));
                        String strL18 = jjdVarF1.isNull(iP28) ? null : jjdVarF1.L(iP28);
                        String strL19 = jjdVarF1.isNull(iP29) ? null : jjdVarF1.L(iP29);
                        Integer num7 = jjdVarF1.isNull(iP30) ? null : new Integer((int) jjdVarF1.getLong(iP30));
                        Integer num8 = jjdVarF1.isNull(iP31) ? null : new Integer((int) jjdVarF1.getLong(iP31));
                        int i10 = iP32;
                        Integer num9 = jjdVarF1.isNull(i10) ? null : new Integer((int) jjdVarF1.getLong(i10));
                        int i11 = iP33;
                        String strL20 = jjdVarF1.isNull(i11) ? null : jjdVarF1.L(i11);
                        int i12 = iP34;
                        Integer num10 = jjdVarF1.isNull(i12) ? null : new Integer((int) jjdVarF1.getLong(i12));
                        int i13 = iP35;
                        Integer num11 = jjdVarF1.isNull(i13) ? null : new Integer((int) jjdVarF1.getLong(i13));
                        Integer num12 = jjdVarF1.isNull(iP36) ? null : new Integer((int) jjdVarF1.getLong(iP36));
                        int i14 = iP37;
                        long j4 = jjdVarF1.getLong(i14);
                        int i15 = iP38;
                        String strL21 = jjdVarF1.L(i15);
                        strL21.getClass();
                        se6 se6VarValueOf = se6.valueOf(strL21);
                        int i16 = iP19;
                        int i17 = iP39;
                        String strL22 = jjdVarF1.L(i17);
                        strL22.getClass();
                        iP39 = i17;
                        int i18 = iP40;
                        int i19 = iP41;
                        int i20 = iP42;
                        arrayList6.add(new x1j(j3, strL12, strL13, strL14, strL15, strL16, num5, strL17, num6, strL18, strL19, num7, num8, num9, strL20, num10, num11, num12, j4, se6VarValueOf, re6.valueOf(strL22), (int) jjdVarF1.getLong(i18), jjdVarF1.getLong(i19), jjdVarF1.getLong(i20)));
                        iP30 = iP30;
                        iP32 = i10;
                        iP34 = i12;
                        iP35 = i13;
                        iP38 = i15;
                        iP42 = i20;
                        iP19 = i16;
                        iP20 = iP20;
                        iP37 = i14;
                        iP31 = iP31;
                        iP33 = i11;
                        iP40 = i18;
                        iP41 = i19;
                        iP21 = iP21;
                        break;
                    }
                    return arrayList6;
                } finally {
                    jjdVarF1.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lhg(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
    }
}
