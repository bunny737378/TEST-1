package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class qtg extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ utg y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qtg(utg utgVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = utgVar;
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
            case 1:
                break;
        }
        return ((qtg) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        utg utgVar = this.y;
        switch (b) {
            case 0:
                qtg qtgVar = new qtg(utgVar, ja3Var, (byte) 0);
                qtgVar.x = obj;
                return qtgVar;
            case 1:
                qtg qtgVar2 = new qtg(utgVar, ja3Var, (byte) 1);
                qtgVar2.x = obj;
                return qtgVar2;
            default:
                qtg qtgVar3 = new qtg(utgVar, ja3Var, (byte) 2);
                qtgVar3.x = obj;
                return qtgVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        int i;
        String strL;
        byte b = this.w;
        utg utgVar = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM sync_queue ORDER BY created_at ASC");
                try {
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
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        long j = jjdVarF0.getLong(iP);
                        rmg rmgVarQ = hi2.q(jjdVarF0.L(iP2));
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
                        if (jjdVarF0.isNull(i3)) {
                            i = iP;
                            strL = null;
                        } else {
                            i = iP;
                            strL = jjdVarF0.L(i3);
                        }
                        String strL8 = jjdVarF0.isNull(iP15) ? null : jjdVarF0.L(iP15);
                        int i4 = iP15;
                        int i5 = iP16;
                        String strL9 = jjdVarF0.isNull(i5) ? null : jjdVarF0.L(i5);
                        iP16 = i5;
                        iP17 = iP17;
                        String strL10 = jjdVarF0.isNull(iP17) ? null : jjdVarF0.L(iP17);
                        int i6 = iP18;
                        int i7 = iP4;
                        ArrayList arrayList2 = arrayList;
                        arrayList2.add(new vtg(j, rmgVarQ, wh9VarO, strL2, num, num2, strL3, strL4, strL5, strL6, j2, i2, strL7, strL, strL8, strL9, strL10, ((int) jjdVarF0.getLong(i6)) != 0));
                        iP14 = i3;
                        iP5 = iP5;
                        arrayList = arrayList2;
                        iP4 = i7;
                        iP18 = i6;
                        iP = i;
                        iP15 = i4;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                utg utgVar2 = utgVar;
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM sync_queue ORDER BY created_at ASC LIMIT ?");
                try {
                    jjdVarF1.e(1, 500L);
                    int iP19 = dtk.p(jjdVarF1, "id");
                    int iP20 = dtk.p(jjdVarF1, "operation_type");
                    int iP21 = dtk.p(jjdVarF1, "media_type");
                    int iP22 = dtk.p(jjdVarF1, "backend_id");
                    int iP23 = dtk.p(jjdVarF1, "season_number");
                    int iP24 = dtk.p(jjdVarF1, "episode_number");
                    int iP25 = dtk.p(jjdVarF1, "payload");
                    int iP26 = dtk.p(jjdVarF1, "rated_at");
                    int iP27 = dtk.p(jjdVarF1, "listed_at");
                    int iP28 = dtk.p(jjdVarF1, "watched_at");
                    int iP29 = dtk.p(jjdVarF1, "created_at");
                    int iP30 = dtk.p(jjdVarF1, "retry_count");
                    int iP31 = dtk.p(jjdVarF1, "last_error");
                    int iP32 = dtk.p(jjdVarF1, "hidden_section");
                    int iP33 = dtk.p(jjdVarF1, "note_text");
                    int iP34 = dtk.p(jjdVarF1, "backend_note_id");
                    int iP35 = dtk.p(jjdVarF1, "owner_slug");
                    int iP36 = dtk.p(jjdVarF1, "is_rewatch");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j3 = jjdVarF1.getLong(iP19);
                        String strL11 = jjdVarF1.L(iP20);
                        int i8 = iP19;
                        utg utgVar3 = utgVar2;
                        int i9 = iP20;
                        hi2 hi2Var = utgVar3.c;
                        rmg rmgVarQ2 = hi2.q(strL11);
                        wh9 wh9VarO2 = hi2.o(jjdVarF1.L(iP21));
                        String strL12 = jjdVarF1.L(iP22);
                        Integer num3 = jjdVarF1.isNull(iP23) ? null : new Integer((int) jjdVarF1.getLong(iP23));
                        Integer num4 = jjdVarF1.isNull(iP24) ? null : new Integer((int) jjdVarF1.getLong(iP24));
                        String strL13 = jjdVarF1.isNull(iP25) ? null : jjdVarF1.L(iP25);
                        String strL14 = jjdVarF1.isNull(iP26) ? null : jjdVarF1.L(iP26);
                        String strL15 = jjdVarF1.isNull(iP27) ? null : jjdVarF1.L(iP27);
                        String strL16 = jjdVarF1.isNull(iP28) ? null : jjdVarF1.L(iP28);
                        long j4 = jjdVarF1.getLong(iP29);
                        int i10 = (int) jjdVarF1.getLong(iP30);
                        String strL17 = jjdVarF1.isNull(iP31) ? null : jjdVarF1.L(iP31);
                        String strL18 = jjdVarF1.isNull(iP32) ? null : jjdVarF1.L(iP32);
                        int i11 = iP33;
                        String strL19 = jjdVarF1.isNull(i11) ? null : jjdVarF1.L(i11);
                        int i12 = iP23;
                        int i13 = iP34;
                        String strL20 = jjdVarF1.isNull(i13) ? null : jjdVarF1.L(i13);
                        iP34 = i13;
                        iP35 = iP35;
                        String strL21 = jjdVarF1.isNull(iP35) ? null : jjdVarF1.L(iP35);
                        int i14 = iP36;
                        int i15 = iP22;
                        arrayList3.add(new vtg(j3, rmgVarQ2, wh9VarO2, strL12, num3, num4, strL13, strL14, strL15, strL16, j4, i10, strL17, strL18, strL19, strL20, strL21, ((int) jjdVarF1.getLong(i14)) != 0));
                        iP22 = i15;
                        iP19 = i8;
                        iP25 = iP25;
                        iP36 = i14;
                        iP23 = i12;
                        iP33 = i11;
                        iP20 = i9;
                        utgVar2 = utgVar3;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF1.close();
                }
            default:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT * FROM sync_queue\n        WHERE operation_type IN ('CREATE_LIST', 'UPDATE_LIST', 'DELETE_LIST', 'ADD_LIST_ITEM', 'REMOVE_LIST_ITEM', 'REORDER_LIST', 'LIKE_LIST', 'UNLIKE_LIST', 'REORDER_FAVOURITES', 'CREATE_SMART_LIST', 'UPDATE_SMART_LIST', 'DELETE_SMART_LIST', 'CREATE_SAVED_FILTER', 'UPDATE_SAVED_FILTER', 'DELETE_SAVED_FILTER')\n        ORDER BY created_at ASC\n    ");
                try {
                    int iP37 = dtk.p(jjdVarF2, "id");
                    int iP38 = dtk.p(jjdVarF2, "operation_type");
                    int iP39 = dtk.p(jjdVarF2, "media_type");
                    int iP40 = dtk.p(jjdVarF2, "backend_id");
                    int iP41 = dtk.p(jjdVarF2, "season_number");
                    int iP42 = dtk.p(jjdVarF2, "episode_number");
                    int iP43 = dtk.p(jjdVarF2, "payload");
                    int iP44 = dtk.p(jjdVarF2, "rated_at");
                    int iP45 = dtk.p(jjdVarF2, "listed_at");
                    int iP46 = dtk.p(jjdVarF2, "watched_at");
                    int iP47 = dtk.p(jjdVarF2, "created_at");
                    int iP48 = dtk.p(jjdVarF2, "retry_count");
                    int iP49 = dtk.p(jjdVarF2, "last_error");
                    int iP50 = dtk.p(jjdVarF2, "hidden_section");
                    int iP51 = dtk.p(jjdVarF2, "note_text");
                    int iP52 = dtk.p(jjdVarF2, "backend_note_id");
                    int iP53 = dtk.p(jjdVarF2, "owner_slug");
                    int iP54 = dtk.p(jjdVarF2, "is_rewatch");
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j5 = jjdVarF2.getLong(iP37);
                        String strL22 = jjdVarF2.L(iP38);
                        int i16 = iP38;
                        utg utgVar4 = utgVar;
                        int i17 = iP37;
                        hi2 hi2Var2 = utgVar4.c;
                        rmg rmgVarQ3 = hi2.q(strL22);
                        wh9 wh9VarO3 = hi2.o(jjdVarF2.L(iP39));
                        String strL23 = jjdVarF2.L(iP40);
                        Integer num5 = jjdVarF2.isNull(iP41) ? null : new Integer((int) jjdVarF2.getLong(iP41));
                        Integer num6 = jjdVarF2.isNull(iP42) ? null : new Integer((int) jjdVarF2.getLong(iP42));
                        String strL24 = jjdVarF2.isNull(iP43) ? null : jjdVarF2.L(iP43);
                        String strL25 = jjdVarF2.isNull(iP44) ? null : jjdVarF2.L(iP44);
                        String strL26 = jjdVarF2.isNull(iP45) ? null : jjdVarF2.L(iP45);
                        String strL27 = jjdVarF2.isNull(iP46) ? null : jjdVarF2.L(iP46);
                        long j6 = jjdVarF2.getLong(iP47);
                        int i18 = (int) jjdVarF2.getLong(iP48);
                        String strL28 = jjdVarF2.isNull(iP49) ? null : jjdVarF2.L(iP49);
                        String strL29 = jjdVarF2.isNull(iP50) ? null : jjdVarF2.L(iP50);
                        int i19 = iP51;
                        String strL30 = jjdVarF2.isNull(i19) ? null : jjdVarF2.L(i19);
                        int i20 = iP39;
                        int i21 = iP52;
                        String strL31 = jjdVarF2.isNull(i21) ? null : jjdVarF2.L(i21);
                        iP52 = i21;
                        iP53 = iP53;
                        String strL32 = jjdVarF2.isNull(iP53) ? null : jjdVarF2.L(iP53);
                        int i22 = iP54;
                        int i23 = iP40;
                        arrayList4.add(new vtg(j5, rmgVarQ3, wh9VarO3, strL23, num5, num6, strL24, strL25, strL26, strL27, j6, i18, strL28, strL29, strL30, strL31, strL32, ((int) jjdVarF2.getLong(i22)) != 0));
                        iP39 = i20;
                        iP51 = i19;
                        iP40 = i23;
                        iP38 = i16;
                        iP41 = iP41;
                        iP54 = i22;
                        iP37 = i17;
                        utgVar = utgVar4;
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF2.close();
                }
        }
    }
}
