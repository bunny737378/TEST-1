package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wwi implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ wwi(byte b) {
        this.q = b;
    }

    private final Object a(Object obj) throws Exception {
        bjd bjdVar = (bjd) obj;
        bjdVar.getClass();
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        try {
            jjdVarF0.e(1, 20L);
            int iP = nal.p(jjdVarF0, "id");
            int iP2 = nal.p(jjdVarF0, "state");
            int iP3 = nal.p(jjdVarF0, "worker_class_name");
            int iP4 = nal.p(jjdVarF0, "input_merger_class_name");
            int iP5 = nal.p(jjdVarF0, "input");
            int iP6 = nal.p(jjdVarF0, "output");
            int iP7 = nal.p(jjdVarF0, "initial_delay");
            int iP8 = nal.p(jjdVarF0, "interval_duration");
            int iP9 = nal.p(jjdVarF0, "flex_duration");
            int iP10 = nal.p(jjdVarF0, "run_attempt_count");
            int iP11 = nal.p(jjdVarF0, "backoff_policy");
            int iP12 = nal.p(jjdVarF0, "backoff_delay_duration");
            int iP13 = nal.p(jjdVarF0, "last_enqueue_time");
            int iP14 = nal.p(jjdVarF0, "minimum_retention_duration");
            int iP15 = nal.p(jjdVarF0, "schedule_requested_at");
            int iP16 = nal.p(jjdVarF0, "run_in_foreground");
            int iP17 = nal.p(jjdVarF0, "out_of_quota_policy");
            int iP18 = nal.p(jjdVarF0, "period_count");
            int iP19 = nal.p(jjdVarF0, "generation");
            int iP20 = nal.p(jjdVarF0, "next_schedule_time_override");
            int iP21 = nal.p(jjdVarF0, "next_schedule_time_override_generation");
            int iP22 = nal.p(jjdVarF0, "stop_reason");
            int iP23 = nal.p(jjdVarF0, "trace_tag");
            int iP24 = nal.p(jjdVarF0, "backoff_on_system_interruptions");
            int iP25 = nal.p(jjdVarF0, "required_network_type");
            int iP26 = nal.p(jjdVarF0, "required_network_request");
            int iP27 = nal.p(jjdVarF0, "requires_charging");
            int iP28 = nal.p(jjdVarF0, "requires_device_idle");
            int iP29 = nal.p(jjdVarF0, "requires_battery_not_low");
            int iP30 = nal.p(jjdVarF0, "requires_storage_not_low");
            int iP31 = nal.p(jjdVarF0, "trigger_content_update_delay");
            int iP32 = nal.p(jjdVarF0, "trigger_max_content_delay");
            int iP33 = nal.p(jjdVarF0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(iP);
                int i = iP13;
                int i2 = iP14;
                dck dckVarR = qgl.R((int) jjdVarF0.getLong(iP2));
                String strL2 = jjdVarF0.L(iP3);
                String strL3 = jjdVarF0.L(iP4);
                byte[] blob = jjdVarF0.getBlob(iP5);
                ln3 ln3Var = ln3.b;
                ln3 ln3VarU = ick.U(blob);
                ln3 ln3VarU2 = ick.U(jjdVarF0.getBlob(iP6));
                long j = jjdVarF0.getLong(iP7);
                long j2 = jjdVarF0.getLong(iP8);
                long j3 = jjdVarF0.getLong(iP9);
                int i3 = (int) jjdVarF0.getLong(iP10);
                int i4 = iP;
                int i5 = iP2;
                k31 k31VarO = qgl.O((int) jjdVarF0.getLong(iP11));
                long j4 = jjdVarF0.getLong(iP12);
                long j5 = jjdVarF0.getLong(i);
                long j6 = jjdVarF0.getLong(i2);
                int i6 = iP15;
                long j7 = jjdVarF0.getLong(i6);
                iP15 = i6;
                int i7 = iP16;
                int i8 = iP3;
                boolean z = ((int) jjdVarF0.getLong(i7)) != 0;
                int i9 = iP17;
                int i10 = iP4;
                hua huaVarQ = qgl.Q((int) jjdVarF0.getLong(i9));
                int i11 = iP18;
                int i12 = (int) jjdVarF0.getLong(i11);
                int i13 = iP19;
                int i14 = (int) jjdVarF0.getLong(i13);
                int i15 = iP20;
                long j8 = jjdVarF0.getLong(i15);
                int i16 = iP21;
                int i17 = (int) jjdVarF0.getLong(i16);
                iP21 = i16;
                iP22 = iP22;
                int i18 = (int) jjdVarF0.getLong(iP22);
                int i19 = iP23;
                Boolean boolValueOf = null;
                String strL4 = jjdVarF0.isNull(i19) ? null : jjdVarF0.L(i19);
                int i20 = iP24;
                Integer numValueOf = jjdVarF0.isNull(i20) ? null : Integer.valueOf((int) jjdVarF0.getLong(i20));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                Boolean bool = boolValueOf;
                int i21 = iP25;
                taa taaVarP = qgl.P((int) jjdVarF0.getLong(i21));
                int i22 = iP26;
                eaa eaaVarO0 = qgl.o0(jjdVarF0.getBlob(i22));
                int i23 = iP27;
                boolean z2 = ((int) jjdVarF0.getLong(i23)) != 0;
                int i24 = iP28;
                boolean z3 = ((int) jjdVarF0.getLong(i24)) != 0;
                int i25 = iP29;
                boolean z4 = ((int) jjdVarF0.getLong(i25)) != 0;
                iP29 = i25;
                int i26 = iP30;
                int i27 = iP31;
                int i28 = iP32;
                iP31 = i27;
                int i29 = iP33;
                arrayList.add(new bdk(strL, dckVarR, strL2, strL3, ln3VarU, ln3VarU2, j, j2, j3, new f63(eaaVarO0, taaVarP, z2, z3, z4, ((int) jjdVarF0.getLong(i26)) != 0, jjdVarF0.getLong(i27), jjdVarF0.getLong(i28), qgl.m(jjdVarF0.getBlob(i29))), i3, k31VarO, j4, j5, j6, j7, z, huaVarQ, i12, i14, j8, i17, i18, strL4, bool));
                iP28 = i24;
                iP4 = i10;
                iP17 = i9;
                iP18 = i11;
                iP19 = i13;
                iP20 = i15;
                iP23 = i19;
                iP24 = i20;
                iP25 = i21;
                iP26 = i22;
                iP27 = i23;
                iP33 = i29;
                iP32 = i28;
                iP30 = i26;
                iP = i4;
                iP3 = i8;
                iP13 = i;
                iP14 = i2;
                iP2 = i5;
                iP16 = i7;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z;
        Boolean boolValueOf3;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                i30 i30Var = (i30) obj;
                return new b1d(i30Var.a, i30Var.b, i30Var.c, i30Var.d);
            case 1:
                return Float.valueOf(((f30) obj).a);
            case 2:
                zh2 zh2Var = (zh2) obj;
                zh2Var.getClass();
                fkj fkjVar = (fkj) zh2Var.b;
                zh2Var.a(pp6.L, new lp6((byte) 4, null, fkjVar.a, fkjVar.b));
                return woiVar;
            case 3:
                zh2 zh2Var2 = (zh2) obj;
                zh2Var2.getClass();
                zh2Var2.a(pp6.L, new uy8((byte) 2, null, ((raj) zh2Var2.b).a));
                return woiVar;
            case 4:
                zh2 zh2Var3 = (zh2) obj;
                zh2Var3.getClass();
                zh2Var3.a(pp6.L, new yuj(((uyj) zh2Var3.b).a, new ef8("WetrakrRetry"), null));
                return woiVar;
            case 5:
                zh2 zh2Var4 = (zh2) obj;
                zh2Var4.getClass();
                nxj nxjVar = (nxj) zh2Var4.b;
                pxj pxjVar = nxjVar.a;
                if (pxjVar != null) {
                    ehj ehjVar = nxjVar.b;
                    if (ehjVar != null) {
                        zh2Var4.a(pp6.L, new wuj(pxjVar, nxjVar.c, ehjVar, null));
                        return woiVar;
                    }
                    ds.i("WetrakrRateLimit needs a WetrakrQuotaSink");
                } else {
                    ds.i("WetrakrRateLimit needs a WetrakrRateLimiter");
                }
                return null;
            case 6:
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("DELETE FROM WorkProgress");
                try {
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 7:
                bjd bjdVar2 = (bjd) obj;
                bjdVar2.getClass();
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM workspec WHERE state=1");
                try {
                    int iP = nal.p(jjdVarF1, "id");
                    int iP2 = nal.p(jjdVarF1, "state");
                    int iP3 = nal.p(jjdVarF1, "worker_class_name");
                    int iP4 = nal.p(jjdVarF1, "input_merger_class_name");
                    int iP5 = nal.p(jjdVarF1, "input");
                    int iP6 = nal.p(jjdVarF1, "output");
                    int iP7 = nal.p(jjdVarF1, "initial_delay");
                    int iP8 = nal.p(jjdVarF1, "interval_duration");
                    int iP9 = nal.p(jjdVarF1, "flex_duration");
                    int iP10 = nal.p(jjdVarF1, "run_attempt_count");
                    int iP11 = nal.p(jjdVarF1, "backoff_policy");
                    int iP12 = nal.p(jjdVarF1, "backoff_delay_duration");
                    int iP13 = nal.p(jjdVarF1, "last_enqueue_time");
                    int iP14 = nal.p(jjdVarF1, "minimum_retention_duration");
                    int iP15 = nal.p(jjdVarF1, "schedule_requested_at");
                    int iP16 = nal.p(jjdVarF1, "run_in_foreground");
                    int iP17 = nal.p(jjdVarF1, "out_of_quota_policy");
                    int iP18 = nal.p(jjdVarF1, "period_count");
                    int iP19 = nal.p(jjdVarF1, "generation");
                    int iP20 = nal.p(jjdVarF1, "next_schedule_time_override");
                    int iP21 = nal.p(jjdVarF1, "next_schedule_time_override_generation");
                    int iP22 = nal.p(jjdVarF1, "stop_reason");
                    int iP23 = nal.p(jjdVarF1, "trace_tag");
                    int iP24 = nal.p(jjdVarF1, "backoff_on_system_interruptions");
                    int iP25 = nal.p(jjdVarF1, "required_network_type");
                    int iP26 = nal.p(jjdVarF1, "required_network_request");
                    int iP27 = nal.p(jjdVarF1, "requires_charging");
                    int iP28 = nal.p(jjdVarF1, "requires_device_idle");
                    int iP29 = nal.p(jjdVarF1, "requires_battery_not_low");
                    int iP30 = nal.p(jjdVarF1, "requires_storage_not_low");
                    int iP31 = nal.p(jjdVarF1, "trigger_content_update_delay");
                    int iP32 = nal.p(jjdVarF1, "trigger_max_content_delay");
                    int iP33 = nal.p(jjdVarF1, "content_uri_triggers");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL = jjdVarF1.L(iP);
                        int i = iP14;
                        int i2 = iP12;
                        dck dckVarR = qgl.R((int) jjdVarF1.getLong(iP2));
                        String strL2 = jjdVarF1.L(iP3);
                        String strL3 = jjdVarF1.L(iP4);
                        byte[] blob = jjdVarF1.getBlob(iP5);
                        ln3 ln3Var = ln3.b;
                        ln3 ln3VarU = ick.U(blob);
                        ln3 ln3VarU2 = ick.U(jjdVarF1.getBlob(iP6));
                        long j = jjdVarF1.getLong(iP7);
                        long j2 = jjdVarF1.getLong(iP8);
                        long j3 = jjdVarF1.getLong(iP9);
                        int i3 = (int) jjdVarF1.getLong(iP10);
                        int i4 = iP4;
                        int i5 = iP3;
                        k31 k31VarO = qgl.O((int) jjdVarF1.getLong(iP11));
                        long j4 = jjdVarF1.getLong(i2);
                        long j5 = jjdVarF1.getLong(iP13);
                        long j6 = jjdVarF1.getLong(i);
                        int i6 = iP15;
                        long j7 = jjdVarF1.getLong(i6);
                        iP15 = i6;
                        int i7 = iP16;
                        int i8 = iP2;
                        boolean z2 = ((int) jjdVarF1.getLong(i7)) != 0;
                        int i9 = iP17;
                        int i10 = iP;
                        hua huaVarQ = qgl.Q((int) jjdVarF1.getLong(i9));
                        int i11 = iP18;
                        int i12 = (int) jjdVarF1.getLong(i11);
                        int i13 = iP19;
                        int i14 = (int) jjdVarF1.getLong(i13);
                        int i15 = iP20;
                        long j8 = jjdVarF1.getLong(i15);
                        int i16 = iP21;
                        int i17 = (int) jjdVarF1.getLong(i16);
                        iP21 = i16;
                        iP22 = iP22;
                        int i18 = (int) jjdVarF1.getLong(iP22);
                        iP23 = iP23;
                        String strL4 = jjdVarF1.isNull(iP23) ? null : jjdVarF1.L(iP23);
                        int i19 = iP24;
                        Integer numValueOf = jjdVarF1.isNull(i19) ? null : Integer.valueOf((int) jjdVarF1.getLong(i19));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        } else {
                            boolValueOf = null;
                        }
                        int i20 = iP25;
                        taa taaVarP = qgl.P((int) jjdVarF1.getLong(i20));
                        int i21 = iP26;
                        eaa eaaVarO0 = qgl.o0(jjdVarF1.getBlob(i21));
                        int i22 = iP27;
                        boolean z3 = ((int) jjdVarF1.getLong(i22)) != 0;
                        int i23 = iP28;
                        boolean z4 = ((int) jjdVarF1.getLong(i23)) != 0;
                        int i24 = iP29;
                        boolean z5 = ((int) jjdVarF1.getLong(i24)) != 0;
                        iP29 = i24;
                        int i25 = iP30;
                        int i26 = iP31;
                        int i27 = iP32;
                        iP31 = i26;
                        int i28 = iP33;
                        arrayList.add(new bdk(strL, dckVarR, strL2, strL3, ln3VarU, ln3VarU2, j, j2, j3, new f63(eaaVarO0, taaVarP, z3, z4, z5, ((int) jjdVarF1.getLong(i25)) != 0, jjdVarF1.getLong(i26), jjdVarF1.getLong(i27), qgl.m(jjdVarF1.getBlob(i28))), i3, k31VarO, j4, j5, j6, j7, z2, huaVarQ, i12, i14, j8, i17, i18, strL4, boolValueOf));
                        iP28 = i23;
                        iP = i10;
                        iP17 = i9;
                        iP18 = i11;
                        iP19 = i13;
                        iP20 = i15;
                        iP24 = i19;
                        iP25 = i20;
                        iP26 = i21;
                        iP27 = i22;
                        iP33 = i28;
                        iP32 = i27;
                        iP30 = i25;
                        iP3 = i5;
                        iP12 = i2;
                        iP14 = i;
                        iP4 = i4;
                        iP2 = i8;
                        iP16 = i7;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
            case 8:
                bjd bjdVar3 = (bjd) obj;
                bjdVar3.getClass();
                jjd jjdVarF2 = bjdVar3.f0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
                try {
                    int iP34 = nal.p(jjdVarF2, "id");
                    int iP35 = nal.p(jjdVarF2, "state");
                    int iP36 = nal.p(jjdVarF2, "worker_class_name");
                    int iP37 = nal.p(jjdVarF2, "input_merger_class_name");
                    int iP38 = nal.p(jjdVarF2, "input");
                    int iP39 = nal.p(jjdVarF2, "output");
                    int iP40 = nal.p(jjdVarF2, "initial_delay");
                    int iP41 = nal.p(jjdVarF2, "interval_duration");
                    int iP42 = nal.p(jjdVarF2, "flex_duration");
                    int iP43 = nal.p(jjdVarF2, "run_attempt_count");
                    int iP44 = nal.p(jjdVarF2, "backoff_policy");
                    int iP45 = nal.p(jjdVarF2, "backoff_delay_duration");
                    int iP46 = nal.p(jjdVarF2, "last_enqueue_time");
                    int iP47 = nal.p(jjdVarF2, "minimum_retention_duration");
                    int iP48 = nal.p(jjdVarF2, "schedule_requested_at");
                    int iP49 = nal.p(jjdVarF2, "run_in_foreground");
                    int iP50 = nal.p(jjdVarF2, "out_of_quota_policy");
                    int iP51 = nal.p(jjdVarF2, "period_count");
                    int iP52 = nal.p(jjdVarF2, "generation");
                    int iP53 = nal.p(jjdVarF2, "next_schedule_time_override");
                    int iP54 = nal.p(jjdVarF2, "next_schedule_time_override_generation");
                    int iP55 = nal.p(jjdVarF2, "stop_reason");
                    int iP56 = nal.p(jjdVarF2, "trace_tag");
                    int iP57 = nal.p(jjdVarF2, "backoff_on_system_interruptions");
                    int iP58 = nal.p(jjdVarF2, "required_network_type");
                    int iP59 = nal.p(jjdVarF2, "required_network_request");
                    int iP60 = nal.p(jjdVarF2, "requires_charging");
                    int iP61 = nal.p(jjdVarF2, "requires_device_idle");
                    int iP62 = nal.p(jjdVarF2, "requires_battery_not_low");
                    int iP63 = nal.p(jjdVarF2, "requires_storage_not_low");
                    int iP64 = nal.p(jjdVarF2, "trigger_content_update_delay");
                    int iP65 = nal.p(jjdVarF2, "trigger_max_content_delay");
                    int iP66 = nal.p(jjdVarF2, "content_uri_triggers");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        String strL5 = jjdVarF2.L(iP34);
                        int i29 = iP47;
                        int i30 = iP45;
                        dck dckVarR2 = qgl.R((int) jjdVarF2.getLong(iP35));
                        String strL6 = jjdVarF2.L(iP36);
                        String strL7 = jjdVarF2.L(iP37);
                        byte[] blob2 = jjdVarF2.getBlob(iP38);
                        ln3 ln3Var2 = ln3.b;
                        ln3 ln3VarU3 = ick.U(blob2);
                        ln3 ln3VarU4 = ick.U(jjdVarF2.getBlob(iP39));
                        long j9 = jjdVarF2.getLong(iP40);
                        long j10 = jjdVarF2.getLong(iP41);
                        long j11 = jjdVarF2.getLong(iP42);
                        int i31 = (int) jjdVarF2.getLong(iP43);
                        int i32 = iP37;
                        int i33 = iP36;
                        k31 k31VarO2 = qgl.O((int) jjdVarF2.getLong(iP44));
                        long j12 = jjdVarF2.getLong(i30);
                        long j13 = jjdVarF2.getLong(iP46);
                        long j14 = jjdVarF2.getLong(i29);
                        int i34 = iP48;
                        long j15 = jjdVarF2.getLong(i34);
                        int i35 = iP35;
                        int i36 = iP49;
                        boolean z6 = ((int) jjdVarF2.getLong(i36)) != 0;
                        int i37 = iP34;
                        int i38 = iP50;
                        hua huaVarQ2 = qgl.Q((int) jjdVarF2.getLong(i38));
                        iP50 = i38;
                        int i39 = iP51;
                        int i40 = (int) jjdVarF2.getLong(i39);
                        iP51 = i39;
                        int i41 = iP52;
                        int i42 = (int) jjdVarF2.getLong(i41);
                        int i43 = iP53;
                        long j16 = jjdVarF2.getLong(i43);
                        int i44 = iP54;
                        int i45 = (int) jjdVarF2.getLong(i44);
                        iP54 = i44;
                        iP55 = iP55;
                        int i46 = (int) jjdVarF2.getLong(iP55);
                        iP56 = iP56;
                        String strL8 = jjdVarF2.isNull(iP56) ? null : jjdVarF2.L(iP56);
                        int i47 = iP57;
                        Integer numValueOf2 = jjdVarF2.isNull(i47) ? null : Integer.valueOf((int) jjdVarF2.getLong(i47));
                        if (numValueOf2 != null) {
                            boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                        } else {
                            boolValueOf2 = null;
                        }
                        int i48 = iP58;
                        taa taaVarP2 = qgl.P((int) jjdVarF2.getLong(i48));
                        int i49 = iP59;
                        eaa eaaVarO1 = qgl.o0(jjdVarF2.getBlob(i49));
                        int i50 = iP60;
                        boolean z7 = ((int) jjdVarF2.getLong(i50)) != 0;
                        int i51 = iP61;
                        boolean z8 = ((int) jjdVarF2.getLong(i51)) != 0;
                        int i52 = iP62;
                        boolean z9 = ((int) jjdVarF2.getLong(i52)) != 0;
                        iP62 = i52;
                        int i53 = iP63;
                        int i54 = iP64;
                        int i55 = iP65;
                        iP64 = i54;
                        int i56 = iP66;
                        arrayList2.add(new bdk(strL5, dckVarR2, strL6, strL7, ln3VarU3, ln3VarU4, j9, j10, j11, new f63(eaaVarO1, taaVarP2, z7, z8, z9, ((int) jjdVarF2.getLong(i53)) != 0, jjdVarF2.getLong(i54), jjdVarF2.getLong(i55), qgl.m(jjdVarF2.getBlob(i56))), i31, k31VarO2, j12, j13, j14, j15, z6, huaVarQ2, i40, i42, j16, i45, i46, strL8, boolValueOf2));
                        iP34 = i37;
                        iP49 = i36;
                        iP52 = i41;
                        iP53 = i43;
                        iP57 = i47;
                        iP58 = i48;
                        iP59 = i49;
                        iP60 = i50;
                        iP61 = i51;
                        iP66 = i56;
                        iP65 = i55;
                        iP63 = i53;
                        iP47 = i29;
                        iP36 = i33;
                        iP37 = i32;
                        iP35 = i35;
                        iP48 = i34;
                        iP45 = i30;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF2.close();
                }
            case 9:
                bjd bjdVar4 = (bjd) obj;
                bjdVar4.getClass();
                jjd jjdVarF3 = bjdVar4.f0("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
                try {
                    if (jjdVarF3.Z()) {
                        z = false;
                        if (((int) jjdVarF3.getLong(0)) != 0) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                    jjdVarF3.close();
                    return Boolean.valueOf(z);
                } catch (Throwable th) {
                    jjdVarF3.close();
                    throw th;
                }
            case 10:
                bjd bjdVar5 = (bjd) obj;
                bjdVar5.getClass();
                jjd jjdVarF4 = bjdVar5.f0("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
                try {
                    jjdVarF4.e(1, 200L);
                    int iP67 = nal.p(jjdVarF4, "id");
                    int iP68 = nal.p(jjdVarF4, "state");
                    int iP69 = nal.p(jjdVarF4, "worker_class_name");
                    int iP70 = nal.p(jjdVarF4, "input_merger_class_name");
                    int iP71 = nal.p(jjdVarF4, "input");
                    int iP72 = nal.p(jjdVarF4, "output");
                    int iP73 = nal.p(jjdVarF4, "initial_delay");
                    int iP74 = nal.p(jjdVarF4, "interval_duration");
                    int iP75 = nal.p(jjdVarF4, "flex_duration");
                    int iP76 = nal.p(jjdVarF4, "run_attempt_count");
                    int iP77 = nal.p(jjdVarF4, "backoff_policy");
                    int iP78 = nal.p(jjdVarF4, "backoff_delay_duration");
                    int iP79 = nal.p(jjdVarF4, "last_enqueue_time");
                    int iP80 = nal.p(jjdVarF4, "minimum_retention_duration");
                    int iP81 = nal.p(jjdVarF4, "schedule_requested_at");
                    int iP82 = nal.p(jjdVarF4, "run_in_foreground");
                    int iP83 = nal.p(jjdVarF4, "out_of_quota_policy");
                    int iP84 = nal.p(jjdVarF4, "period_count");
                    int iP85 = nal.p(jjdVarF4, "generation");
                    int iP86 = nal.p(jjdVarF4, "next_schedule_time_override");
                    int iP87 = nal.p(jjdVarF4, "next_schedule_time_override_generation");
                    int iP88 = nal.p(jjdVarF4, "stop_reason");
                    int iP89 = nal.p(jjdVarF4, "trace_tag");
                    int iP90 = nal.p(jjdVarF4, "backoff_on_system_interruptions");
                    int iP91 = nal.p(jjdVarF4, "required_network_type");
                    int iP92 = nal.p(jjdVarF4, "required_network_request");
                    int iP93 = nal.p(jjdVarF4, "requires_charging");
                    int iP94 = nal.p(jjdVarF4, "requires_device_idle");
                    int iP95 = nal.p(jjdVarF4, "requires_battery_not_low");
                    int iP96 = nal.p(jjdVarF4, "requires_storage_not_low");
                    int iP97 = nal.p(jjdVarF4, "trigger_content_update_delay");
                    int iP98 = nal.p(jjdVarF4, "trigger_max_content_delay");
                    int iP99 = nal.p(jjdVarF4, "content_uri_triggers");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        String strL9 = jjdVarF4.L(iP67);
                        int i57 = iP79;
                        int i58 = iP80;
                        dck dckVarR3 = qgl.R((int) jjdVarF4.getLong(iP68));
                        String strL10 = jjdVarF4.L(iP69);
                        String strL11 = jjdVarF4.L(iP70);
                        byte[] blob3 = jjdVarF4.getBlob(iP71);
                        ln3 ln3Var3 = ln3.b;
                        ln3 ln3VarU5 = ick.U(blob3);
                        ln3 ln3VarU6 = ick.U(jjdVarF4.getBlob(iP72));
                        long j17 = jjdVarF4.getLong(iP73);
                        long j18 = jjdVarF4.getLong(iP74);
                        long j19 = jjdVarF4.getLong(iP75);
                        int i59 = (int) jjdVarF4.getLong(iP76);
                        int i60 = iP70;
                        int i61 = iP69;
                        k31 k31VarO3 = qgl.O((int) jjdVarF4.getLong(iP77));
                        long j20 = jjdVarF4.getLong(iP78);
                        long j21 = jjdVarF4.getLong(i57);
                        long j22 = jjdVarF4.getLong(i58);
                        int i62 = iP81;
                        long j23 = jjdVarF4.getLong(i62);
                        int i63 = iP68;
                        int i64 = iP82;
                        boolean z10 = ((int) jjdVarF4.getLong(i64)) != 0;
                        int i65 = iP67;
                        int i66 = iP83;
                        hua huaVarQ3 = qgl.Q((int) jjdVarF4.getLong(i66));
                        iP83 = i66;
                        int i67 = iP84;
                        int i68 = (int) jjdVarF4.getLong(i67);
                        iP84 = i67;
                        int i69 = iP85;
                        int i70 = (int) jjdVarF4.getLong(i69);
                        int i71 = iP86;
                        long j24 = jjdVarF4.getLong(i71);
                        int i72 = iP87;
                        int i73 = (int) jjdVarF4.getLong(i72);
                        iP87 = i72;
                        iP88 = iP88;
                        int i74 = (int) jjdVarF4.getLong(iP88);
                        iP89 = iP89;
                        String strL12 = jjdVarF4.isNull(iP89) ? null : jjdVarF4.L(iP89);
                        int i75 = iP90;
                        Integer numValueOf3 = jjdVarF4.isNull(i75) ? null : Integer.valueOf((int) jjdVarF4.getLong(i75));
                        if (numValueOf3 != null) {
                            boolValueOf3 = Boolean.valueOf(numValueOf3.intValue() != 0);
                        } else {
                            boolValueOf3 = null;
                        }
                        int i76 = iP91;
                        taa taaVarP3 = qgl.P((int) jjdVarF4.getLong(i76));
                        int i77 = iP92;
                        eaa eaaVarO2 = qgl.o0(jjdVarF4.getBlob(i77));
                        int i78 = iP93;
                        boolean z11 = ((int) jjdVarF4.getLong(i78)) != 0;
                        int i79 = iP94;
                        boolean z12 = ((int) jjdVarF4.getLong(i79)) != 0;
                        int i80 = iP95;
                        boolean z13 = ((int) jjdVarF4.getLong(i80)) != 0;
                        iP95 = i80;
                        int i81 = iP96;
                        int i82 = iP97;
                        int i83 = iP98;
                        iP97 = i82;
                        int i84 = iP99;
                        arrayList3.add(new bdk(strL9, dckVarR3, strL10, strL11, ln3VarU5, ln3VarU6, j17, j18, j19, new f63(eaaVarO2, taaVarP3, z11, z12, z13, ((int) jjdVarF4.getLong(i81)) != 0, jjdVarF4.getLong(i82), jjdVarF4.getLong(i83), qgl.m(jjdVarF4.getBlob(i84))), i59, k31VarO3, j20, j21, j22, j23, z10, huaVarQ3, i68, i70, j24, i73, i74, strL12, boolValueOf3));
                        iP67 = i65;
                        iP82 = i64;
                        iP85 = i69;
                        iP86 = i71;
                        iP90 = i75;
                        iP91 = i76;
                        iP92 = i77;
                        iP93 = i78;
                        iP94 = i79;
                        iP99 = i84;
                        iP98 = i83;
                        iP96 = i81;
                        iP79 = i57;
                        iP69 = i61;
                        iP70 = i60;
                        iP68 = i63;
                        iP81 = i62;
                        iP80 = i58;
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF4.close();
                }
            case 11:
                bjd bjdVar6 = (bjd) obj;
                bjdVar6.getClass();
                jjd jjdVarF5 = bjdVar6.f0("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)");
                try {
                    jjdVarF5.Z();
                    return Integer.valueOf(zsk.J(bjdVar6));
                } finally {
                    jjdVarF5.close();
                }
            case 12:
                return a(obj);
            default:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                return bArr;
        }
    }
}
