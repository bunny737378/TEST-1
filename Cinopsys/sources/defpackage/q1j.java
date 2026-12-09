package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q1j extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ w1j y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1j(w1j w1jVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = w1jVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((q1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        w1j w1jVar = this.y;
        switch (b) {
            case 0:
                q1j q1jVar = new q1j(w1jVar, ja3Var, (byte) 0);
                q1jVar.x = obj;
                return q1jVar;
            default:
                q1j q1jVar2 = new q1j(w1jVar, ja3Var, (byte) 1);
                q1jVar2.x = obj;
                return q1jVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        switch (this.w) {
            case 0:
                w1j w1jVar = this.y;
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                w1j w1jVar2 = w1jVar;
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM watch_history WHERE provenance IN ('LOCAL','UNBOUND','RESTORED') AND seed_attempts < ?");
                try {
                    jjdVarF0.e(1, 8L);
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "backend_history_id");
                    int iP3 = dtk.p(jjdVarF0, "watched_at");
                    int iP4 = dtk.p(jjdVarF0, "media_action");
                    int iP5 = dtk.p(jjdVarF0, "media_type");
                    int iP6 = dtk.p(jjdVarF0, "media_backend_id");
                    int iP7 = dtk.p(jjdVarF0, "media_tmdb_id");
                    int iP8 = dtk.p(jjdVarF0, "media_title");
                    int iP9 = dtk.p(jjdVarF0, "media_year");
                    int iP10 = dtk.p(jjdVarF0, "show_backend_id");
                    int iP11 = dtk.p(jjdVarF0, "show_title");
                    int iP12 = dtk.p(jjdVarF0, "season_number");
                    int iP13 = dtk.p(jjdVarF0, "episode_number");
                    int iP14 = dtk.p(jjdVarF0, "runtime");
                    int iP15 = dtk.p(jjdVarF0, "still_url");
                    int iP16 = dtk.p(jjdVarF0, "show_tmdb_id");
                    int iP17 = dtk.p(jjdVarF0, "watched_hour");
                    int iP18 = dtk.p(jjdVarF0, "watched_day_of_week");
                    int iP19 = dtk.p(jjdVarF0, "created_at");
                    int iP20 = dtk.p(jjdVarF0, "provenance");
                    int iP21 = dtk.p(jjdVarF0, "kind");
                    int iP22 = dtk.p(jjdVarF0, "seed_attempts");
                    int iP23 = dtk.p(jjdVarF0, "last_seed_at");
                    int iP24 = dtk.p(jjdVarF0, "pushed_at");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        long j = jjdVarF0.getLong(iP);
                        String strL = jjdVarF0.L(iP2);
                        String strL2 = jjdVarF0.L(iP3);
                        String strL3 = jjdVarF0.L(iP4);
                        String strL4 = jjdVarF0.L(iP5);
                        String strL5 = jjdVarF0.L(iP6);
                        Integer num = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                        String strL6 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                        Integer num2 = jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9));
                        String strL7 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                        String strL8 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                        Integer num3 = jjdVarF0.isNull(iP12) ? null : new Integer((int) jjdVarF0.getLong(iP12));
                        int i = iP13;
                        Integer num4 = jjdVarF0.isNull(i) ? null : new Integer((int) jjdVarF0.getLong(i));
                        int i2 = iP14;
                        Integer num5 = jjdVarF0.isNull(i2) ? null : new Integer((int) jjdVarF0.getLong(i2));
                        String strL9 = jjdVarF0.isNull(iP15) ? null : jjdVarF0.L(iP15);
                        int i3 = iP16;
                        Integer num6 = jjdVarF0.isNull(i3) ? null : new Integer((int) jjdVarF0.getLong(i3));
                        int i4 = iP17;
                        Integer num7 = jjdVarF0.isNull(i4) ? null : new Integer((int) jjdVarF0.getLong(i4));
                        Integer num8 = jjdVarF0.isNull(iP18) ? null : new Integer((int) jjdVarF0.getLong(iP18));
                        int i5 = iP19;
                        long j2 = jjdVarF0.getLong(i5);
                        int i6 = iP20;
                        String strL10 = jjdVarF0.L(i6);
                        iP19 = i5;
                        w1j w1jVar3 = w1jVar2;
                        hi2 hi2Var = w1jVar3.c;
                        strL10.getClass();
                        se6 se6VarValueOf = se6.valueOf(strL10);
                        int i7 = iP21;
                        String strL11 = jjdVarF0.L(i7);
                        strL11.getClass();
                        re6 re6VarValueOf = re6.valueOf(strL11);
                        w1jVar2 = w1jVar3;
                        iP21 = i7;
                        iP20 = i6;
                        int i8 = iP22;
                        int i9 = iP23;
                        iP22 = i8;
                        int i10 = iP24;
                        arrayList.add(new x1j(j, strL, strL2, strL3, strL4, strL5, num, strL6, num2, strL7, strL8, num3, num4, num5, strL9, num6, num7, num8, j2, se6VarValueOf, re6VarValueOf, (int) jjdVarF0.getLong(i8), jjdVarF0.getLong(i9), jjdVarF0.getLong(i10)));
                        iP24 = i10;
                        iP23 = i9;
                        iP = iP;
                        iP5 = iP5;
                        iP4 = iP4;
                        iP13 = i;
                        iP3 = iP3;
                        iP14 = i2;
                        iP16 = i3;
                        iP17 = i4;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM watch_history WHERE provenance = 'LOCAL' AND seed_attempts < ?");
                try {
                    jjdVarF1.e(1, 8L);
                    int iP25 = dtk.p(jjdVarF1, "id");
                    int iP26 = dtk.p(jjdVarF1, "backend_history_id");
                    int iP27 = dtk.p(jjdVarF1, "watched_at");
                    int iP28 = dtk.p(jjdVarF1, "media_action");
                    int iP29 = dtk.p(jjdVarF1, "media_type");
                    int iP30 = dtk.p(jjdVarF1, "media_backend_id");
                    int iP31 = dtk.p(jjdVarF1, "media_tmdb_id");
                    int iP32 = dtk.p(jjdVarF1, "media_title");
                    int iP33 = dtk.p(jjdVarF1, "media_year");
                    int iP34 = dtk.p(jjdVarF1, "show_backend_id");
                    int iP35 = dtk.p(jjdVarF1, "show_title");
                    int iP36 = dtk.p(jjdVarF1, "season_number");
                    int iP37 = dtk.p(jjdVarF1, "episode_number");
                    int iP38 = dtk.p(jjdVarF1, "runtime");
                    int iP39 = dtk.p(jjdVarF1, "still_url");
                    int iP40 = dtk.p(jjdVarF1, "show_tmdb_id");
                    int iP41 = dtk.p(jjdVarF1, "watched_hour");
                    int iP42 = dtk.p(jjdVarF1, "watched_day_of_week");
                    int iP43 = dtk.p(jjdVarF1, "created_at");
                    int iP44 = dtk.p(jjdVarF1, "provenance");
                    int iP45 = dtk.p(jjdVarF1, "kind");
                    int iP46 = dtk.p(jjdVarF1, "seed_attempts");
                    int iP47 = dtk.p(jjdVarF1, "last_seed_at");
                    int iP48 = dtk.p(jjdVarF1, "pushed_at");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j3 = jjdVarF1.getLong(iP25);
                        String strL12 = jjdVarF1.L(iP26);
                        String strL13 = jjdVarF1.L(iP27);
                        String strL14 = jjdVarF1.L(iP28);
                        String strL15 = jjdVarF1.L(iP29);
                        String strL16 = jjdVarF1.L(iP30);
                        Integer num9 = jjdVarF1.isNull(iP31) ? null : new Integer((int) jjdVarF1.getLong(iP31));
                        String strL17 = jjdVarF1.isNull(iP32) ? null : jjdVarF1.L(iP32);
                        Integer num10 = jjdVarF1.isNull(iP33) ? null : new Integer((int) jjdVarF1.getLong(iP33));
                        String strL18 = jjdVarF1.isNull(iP34) ? null : jjdVarF1.L(iP34);
                        String strL19 = jjdVarF1.isNull(iP35) ? null : jjdVarF1.L(iP35);
                        Integer num11 = jjdVarF1.isNull(iP36) ? null : new Integer((int) jjdVarF1.getLong(iP36));
                        Integer num12 = jjdVarF1.isNull(iP37) ? null : new Integer((int) jjdVarF1.getLong(iP37));
                        Integer num13 = jjdVarF1.isNull(iP38) ? null : new Integer((int) jjdVarF1.getLong(iP38));
                        int i11 = iP39;
                        String strL20 = jjdVarF1.isNull(i11) ? null : jjdVarF1.L(i11);
                        int i12 = iP40;
                        Integer num14 = jjdVarF1.isNull(i12) ? null : new Integer((int) jjdVarF1.getLong(i12));
                        int i13 = iP41;
                        Integer num15 = jjdVarF1.isNull(i13) ? null : new Integer((int) jjdVarF1.getLong(i13));
                        int i14 = iP42;
                        Integer num16 = jjdVarF1.isNull(i14) ? null : new Integer((int) jjdVarF1.getLong(i14));
                        int i15 = iP43;
                        long j4 = jjdVarF1.getLong(i15);
                        int i16 = iP44;
                        String strL21 = jjdVarF1.L(i16);
                        strL21.getClass();
                        se6 se6VarValueOf2 = se6.valueOf(strL21);
                        int i17 = iP45;
                        String strL22 = jjdVarF1.L(i17);
                        strL22.getClass();
                        iP45 = i17;
                        int i18 = iP46;
                        int i19 = iP47;
                        int i20 = iP48;
                        arrayList2.add(new x1j(j3, strL12, strL13, strL14, strL15, strL16, num9, strL17, num10, strL18, strL19, num11, num12, num13, strL20, num14, num15, num16, j4, se6VarValueOf2, re6.valueOf(strL22), (int) jjdVarF1.getLong(i18), jjdVarF1.getLong(i19), jjdVarF1.getLong(i20)));
                        iP27 = iP27;
                        iP39 = i11;
                        iP28 = iP28;
                        iP40 = i12;
                        iP41 = i13;
                        iP42 = i14;
                        iP43 = i15;
                        iP44 = i16;
                        iP46 = i18;
                        iP47 = i19;
                        iP48 = i20;
                        iP25 = iP25;
                        iP29 = iP29;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
