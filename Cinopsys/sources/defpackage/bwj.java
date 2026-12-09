package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bwj implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ bwj(byte b) {
        this.q = b;
        zvj zvjVar = zvj.a;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        switch (this.q) {
            case 0:
                zvj zvjVar = zvj.a;
                List list = (List) obj;
                list.getClass();
                return zvj.p(new ryi((byte) 28), list);
            case 1:
                zvj zvjVar2 = zvj.a;
                List list2 = (List) obj;
                list2.getClass();
                return zvj.p(new kne(1, zvj.a, zvj.class, "hiddenStatus", "hiddenStatus(Lcom/cinopsys/movieshows/core/database/entity/SyncQueueEntity;)Ljava/lang/String;", 0, (byte) 22), list2);
            case 2:
                zvj zvjVar3 = zvj.a;
                List list3 = (List) obj;
                list3.getClass();
                return zvj.p(new kne(1, zvj.a, zvj.class, "hiddenStatus", "hiddenStatus(Lcom/cinopsys/movieshows/core/database/entity/SyncQueueEntity;)Ljava/lang/String;", 0, (byte) 23), list3);
            case 3:
                zvj zvjVar4 = zvj.a;
                List list4 = (List) obj;
                list4.getClass();
                return zvj.o(list4, false);
            case 4:
                zvj zvjVar5 = zvj.a;
                List list5 = (List) obj;
                list5.getClass();
                return zvj.o(list5, true);
            case 5:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.e("preview", "extended", false);
                return woi.a;
            case 6:
                yjj yjjVar = (yjj) obj;
                yjjVar.getClass();
                return yjjVar.d;
            case 7:
                yjj yjjVar2 = (yjj) obj;
                yjjVar2.getClass();
                return yjjVar2.c;
            case 8:
                nx4 nx4Var = (nx4) obj;
                nx4Var.getClass();
                return nx4Var.b();
            case 9:
                nx4 nx4Var2 = (nx4) obj;
                nx4Var2.getClass();
                return Integer.valueOf(nx4Var2.e);
            case 10:
                nx4 nx4Var3 = (nx4) obj;
                nx4Var3.getClass();
                return Integer.valueOf(nx4Var3.d());
            case 11:
                return ((mak) obj).f;
            case 12:
                return ((mak) obj).c;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((mak) obj).e;
            case 14:
                vak vakVar = (vak) obj;
                vakVar.getClass();
                return vakVar;
            case 15:
                t53 t53Var = (t53) obj;
                t53Var.getClass();
                return t53Var.getClass().getSimpleName();
            case 16:
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                try {
                    int i = jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0;
                    jjdVarF0.close();
                    return Integer.valueOf(i);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 17:
                bjd bjdVar2 = (bjd) obj;
                bjdVar2.getClass();
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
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
                        int i2 = iP;
                        int i3 = iP14;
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
                        int i4 = (int) jjdVarF1.getLong(iP10);
                        k31 k31VarO = qgl.O((int) jjdVarF1.getLong(iP11));
                        long j4 = jjdVarF1.getLong(iP12);
                        long j5 = jjdVarF1.getLong(iP13);
                        long j6 = jjdVarF1.getLong(i3);
                        int i5 = iP15;
                        long j7 = jjdVarF1.getLong(i5);
                        int i6 = iP2;
                        int i7 = iP16;
                        int i8 = iP3;
                        boolean z = ((int) jjdVarF1.getLong(i7)) != 0;
                        int i9 = iP17;
                        hua huaVarQ = qgl.Q((int) jjdVarF1.getLong(i9));
                        int i10 = iP18;
                        int i11 = (int) jjdVarF1.getLong(i10);
                        int i12 = iP19;
                        int i13 = (int) jjdVarF1.getLong(i12);
                        int i14 = iP20;
                        long j8 = jjdVarF1.getLong(i14);
                        int i15 = iP21;
                        int i16 = (int) jjdVarF1.getLong(i15);
                        int i17 = iP22;
                        int i18 = (int) jjdVarF1.getLong(i17);
                        int i19 = iP23;
                        Boolean boolValueOf = null;
                        String strL4 = jjdVarF1.isNull(i19) ? null : jjdVarF1.L(i19);
                        int i20 = iP24;
                        Integer numValueOf = jjdVarF1.isNull(i20) ? null : Integer.valueOf((int) jjdVarF1.getLong(i20));
                        if (numValueOf != null) {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        iP24 = i20;
                        int i21 = iP25;
                        Boolean bool = boolValueOf;
                        taa taaVarP = qgl.P((int) jjdVarF1.getLong(i21));
                        int i22 = iP26;
                        eaa eaaVarO0 = qgl.o0(jjdVarF1.getBlob(i22));
                        iP25 = i21;
                        int i23 = iP27;
                        boolean z2 = ((int) jjdVarF1.getLong(i23)) != 0;
                        iP27 = i23;
                        int i24 = iP28;
                        boolean z3 = ((int) jjdVarF1.getLong(i24)) != 0;
                        iP28 = i24;
                        int i25 = iP29;
                        boolean z4 = ((int) jjdVarF1.getLong(i25)) != 0;
                        iP29 = i25;
                        int i26 = iP30;
                        int i27 = iP31;
                        int i28 = iP32;
                        iP31 = i27;
                        int i29 = iP33;
                        iP33 = i29;
                        arrayList.add(new bdk(strL, dckVarR, strL2, strL3, ln3VarU, ln3VarU2, j, j2, j3, new f63(eaaVarO0, taaVarP, z2, z3, z4, ((int) jjdVarF1.getLong(i26)) != 0, jjdVarF1.getLong(i27), jjdVarF1.getLong(i28), qgl.m(jjdVarF1.getBlob(i29))), i4, k31VarO, j4, j5, j6, j7, z, huaVarQ, i11, i13, j8, i16, i18, strL4, bool));
                        iP32 = i28;
                        iP30 = i26;
                        iP = i2;
                        iP14 = i3;
                        iP2 = i6;
                        iP15 = i5;
                        iP18 = i10;
                        iP19 = i12;
                        iP20 = i14;
                        iP21 = i15;
                        iP22 = i17;
                        iP23 = i19;
                        iP26 = i22;
                        iP3 = i8;
                        iP16 = i7;
                        iP17 = i9;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
            case 18:
                ((String) obj).getClass();
                return afk.INSTANCE;
            default:
                ((fhk) obj).getClass();
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ bwj(byte b, boolean z) {
        this.q = b;
    }
}
