package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e60 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;

    public /* synthetic */ e60(String str, byte b) {
        this.q = b;
        this.t = str;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x03f5  */
    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        Long lValueOf;
        dck dckVarR;
        bdk bdkVar;
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = false;
        String str = this.t;
        switch (b) {
            case 0:
                cti ctiVar = (cti) obj;
                ctiVar.getClass();
                str.getClass();
                ctiVar.a = str;
                return woiVar;
            case 1:
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
                try {
                    jjdVarF0.A(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 2:
                bjd bjdVar2 = (bjd) obj;
                bjdVar2.getClass();
                jjd jjdVarF1 = bjdVar2.f0("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                try {
                    jjdVarF1.A(1, str);
                    return Boolean.valueOf(jjdVarF1.Z() && ((int) jjdVarF1.getLong(0)) != 0);
                } finally {
                    jjdVarF1.close();
                }
            case 3:
                bjd bjdVar3 = (bjd) obj;
                bjdVar3.getClass();
                jjd jjdVarF2 = bjdVar3.f0("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                try {
                    jjdVarF2.A(1, str);
                    return Boolean.valueOf(jjdVarF2.Z() && ((int) jjdVarF2.getLong(0)) != 0);
                } finally {
                    jjdVarF2.close();
                }
            case 4:
                l8e l8eVar = (l8e) obj;
                j8e.j(l8eVar, str);
                j8e.r(l8eVar, 5);
                return woiVar;
            case 5:
                bjd bjdVar4 = (bjd) obj;
                bjdVar4.getClass();
                jjd jjdVarF3 = bjdVar4.f0("SELECT long_value FROM Preference where `key`=?");
                try {
                    jjdVarF3.A(1, str);
                    if (jjdVarF3.Z() && !jjdVarF3.isNull(0)) {
                        lValueOf = Long.valueOf(jjdVarF3.getLong(0));
                        break;
                    } else {
                        lValueOf = null;
                    }
                    return lValueOf;
                } finally {
                    jjdVarF3.close();
                }
            case 6:
                j8e.j((l8e) obj, str);
                return woiVar;
            case 7:
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.j(l8eVar2, str);
                return woiVar;
            case 8:
                bjd bjdVar5 = (bjd) obj;
                bjdVar5.getClass();
                jjd jjdVarF4 = bjdVar5.f0("DELETE FROM SystemIdInfo where work_spec_id=?");
                try {
                    jjdVarF4.A(1, str);
                    jjdVarF4.Z();
                    return woiVar;
                } finally {
                    jjdVarF4.close();
                }
            case 9:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.c("Cache-Control", "no-cache");
                kadVar.d(str, "start_date", false);
                kadVar.d(33, "days", false);
                return woiVar;
            case 10:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.c("Cache-Control", "no-cache");
                kadVar2.d(str, "id", false);
                kadVar2.e("full,images", "extended", false);
                return woiVar;
            case 11:
                bjd bjdVar6 = (bjd) obj;
                bjdVar6.getClass();
                jjd jjdVarF5 = bjdVar6.f0("DELETE from WorkProgress where work_spec_id=?");
                try {
                    jjdVarF5.A(1, str);
                    jjdVarF5.Z();
                    return woiVar;
                } finally {
                    jjdVarF5.close();
                }
            case 12:
                bjd bjdVar7 = (bjd) obj;
                bjdVar7.getClass();
                jjd jjdVarF6 = bjdVar7.f0("SELECT state FROM workspec WHERE id=?");
                try {
                    jjdVarF6.A(1, str);
                    if (jjdVarF6.Z()) {
                        Integer numValueOf = jjdVarF6.isNull(0) ? null : Integer.valueOf((int) jjdVarF6.getLong(0));
                        if (numValueOf != null) {
                            dckVarR = qgl.R(numValueOf.intValue());
                        } else {
                            dckVarR = null;
                        }
                        break;
                    } else {
                        dckVarR = null;
                    }
                    return dckVarR;
                } finally {
                    jjdVarF6.close();
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar8 = (bjd) obj;
                bjdVar8.getClass();
                jjd jjdVarF7 = bjdVar8.f0("DELETE FROM workspec WHERE id=?");
                try {
                    jjdVarF7.A(1, str);
                    jjdVarF7.Z();
                    return woiVar;
                } finally {
                    jjdVarF7.close();
                }
            case 14:
                bjd bjdVar9 = (bjd) obj;
                bjdVar9.getClass();
                jjd jjdVarF8 = bjdVar9.f0("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    jjdVarF8.A(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF8.Z()) {
                        String strL = jjdVarF8.L(0);
                        dck dckVarR2 = qgl.R((int) jjdVarF8.getLong(1));
                        strL.getClass();
                        zck zckVar = new zck();
                        zckVar.a = strL;
                        zckVar.b = dckVarR2;
                        arrayList2.add(zckVar);
                    }
                    jjdVarF8.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    jjdVarF8.close();
                    throw th2;
                }
            case 15:
                bjd bjdVar10 = (bjd) obj;
                bjdVar10.getClass();
                jjd jjdVarF9 = bjdVar10.f0("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    jjdVarF9.A(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF9.Z()) {
                        arrayList3.add(jjdVarF9.L(0));
                    }
                    jjdVarF9.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    jjdVarF9.close();
                    throw th3;
                }
            case 16:
                bjd bjdVar11 = (bjd) obj;
                bjdVar11.getClass();
                jjd jjdVarF10 = bjdVar11.f0("SELECT * FROM workspec WHERE id=?");
                try {
                    jjdVarF10.A(1, str);
                    int iP = nal.p(jjdVarF10, "id");
                    int iP2 = nal.p(jjdVarF10, "state");
                    int iP3 = nal.p(jjdVarF10, "worker_class_name");
                    int iP4 = nal.p(jjdVarF10, "input_merger_class_name");
                    int iP5 = nal.p(jjdVarF10, "input");
                    int iP6 = nal.p(jjdVarF10, "output");
                    int iP7 = nal.p(jjdVarF10, "initial_delay");
                    int iP8 = nal.p(jjdVarF10, "interval_duration");
                    int iP9 = nal.p(jjdVarF10, "flex_duration");
                    int iP10 = nal.p(jjdVarF10, "run_attempt_count");
                    int iP11 = nal.p(jjdVarF10, "backoff_policy");
                    int iP12 = nal.p(jjdVarF10, "backoff_delay_duration");
                    int iP13 = nal.p(jjdVarF10, "last_enqueue_time");
                    int iP14 = nal.p(jjdVarF10, "minimum_retention_duration");
                    int iP15 = nal.p(jjdVarF10, "schedule_requested_at");
                    int iP16 = nal.p(jjdVarF10, "run_in_foreground");
                    int iP17 = nal.p(jjdVarF10, "out_of_quota_policy");
                    int iP18 = nal.p(jjdVarF10, "period_count");
                    int iP19 = nal.p(jjdVarF10, "generation");
                    int iP20 = nal.p(jjdVarF10, "next_schedule_time_override");
                    int iP21 = nal.p(jjdVarF10, "next_schedule_time_override_generation");
                    int iP22 = nal.p(jjdVarF10, "stop_reason");
                    int iP23 = nal.p(jjdVarF10, "trace_tag");
                    int iP24 = nal.p(jjdVarF10, "backoff_on_system_interruptions");
                    int iP25 = nal.p(jjdVarF10, "required_network_type");
                    int iP26 = nal.p(jjdVarF10, "required_network_request");
                    int iP27 = nal.p(jjdVarF10, "requires_charging");
                    int iP28 = nal.p(jjdVarF10, "requires_device_idle");
                    int iP29 = nal.p(jjdVarF10, "requires_battery_not_low");
                    int iP30 = nal.p(jjdVarF10, "requires_storage_not_low");
                    int iP31 = nal.p(jjdVarF10, "trigger_content_update_delay");
                    int iP32 = nal.p(jjdVarF10, "trigger_max_content_delay");
                    int iP33 = nal.p(jjdVarF10, "content_uri_triggers");
                    if (jjdVarF10.Z()) {
                        String strL2 = jjdVarF10.L(iP);
                        dck dckVarR3 = qgl.R((int) jjdVarF10.getLong(iP2));
                        String strL3 = jjdVarF10.L(iP3);
                        String strL4 = jjdVarF10.L(iP4);
                        byte[] blob = jjdVarF10.getBlob(iP5);
                        ln3 ln3Var = ln3.b;
                        ln3 ln3VarU = ick.U(blob);
                        ln3 ln3VarU2 = ick.U(jjdVarF10.getBlob(iP6));
                        long j = jjdVarF10.getLong(iP7);
                        long j2 = jjdVarF10.getLong(iP8);
                        long j3 = jjdVarF10.getLong(iP9);
                        int i = (int) jjdVarF10.getLong(iP10);
                        k31 k31VarO = qgl.O((int) jjdVarF10.getLong(iP11));
                        long j4 = jjdVarF10.getLong(iP12);
                        long j5 = jjdVarF10.getLong(iP13);
                        long j6 = jjdVarF10.getLong(iP14);
                        long j7 = jjdVarF10.getLong(iP15);
                        boolean z2 = ((int) jjdVarF10.getLong(iP16)) != 0;
                        hua huaVarQ = qgl.Q((int) jjdVarF10.getLong(iP17));
                        int i2 = (int) jjdVarF10.getLong(iP18);
                        int i3 = (int) jjdVarF10.getLong(iP19);
                        long j8 = jjdVarF10.getLong(iP20);
                        int i4 = (int) jjdVarF10.getLong(iP21);
                        int i5 = (int) jjdVarF10.getLong(iP22);
                        String strL5 = jjdVarF10.isNull(iP23) ? null : jjdVarF10.L(iP23);
                        Integer numValueOf2 = jjdVarF10.isNull(iP24) ? null : Integer.valueOf((int) jjdVarF10.getLong(iP24));
                        bdkVar = new bdk(strL2, dckVarR3, strL3, strL4, ln3VarU, ln3VarU2, j, j2, j3, new f63(qgl.o0(jjdVarF10.getBlob(iP26)), qgl.P((int) jjdVarF10.getLong(iP25)), ((int) jjdVarF10.getLong(iP27)) != 0, ((int) jjdVarF10.getLong(iP28)) != 0, ((int) jjdVarF10.getLong(iP29)) != 0, ((int) jjdVarF10.getLong(iP30)) != 0, jjdVarF10.getLong(iP31), jjdVarF10.getLong(iP32), qgl.m(jjdVarF10.getBlob(iP33))), i, k31VarO, j4, j5, j6, j7, z2, huaVarQ, i2, i3, j8, i4, i5, strL5, numValueOf2 != null ? Boolean.valueOf(numValueOf2.intValue() != 0) : null);
                    } else {
                        bdkVar = null;
                    }
                    return bdkVar;
                } finally {
                    jjdVarF10.close();
                }
            case 17:
                bjd bjdVar12 = (bjd) obj;
                bjdVar12.getClass();
                jjd jjdVarF11 = bjdVar12.f0("SELECT COUNT(*) > 0 FROM workspec WHERE id=? AND state=0 AND schedule_requested_at<>-1");
                try {
                    jjdVarF11.A(1, str);
                    if (jjdVarF11.Z() && ((int) jjdVarF11.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF11.close();
                }
            case 18:
                bjd bjdVar13 = (bjd) obj;
                bjdVar13.getClass();
                jjd jjdVarF12 = bjdVar13.f0("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                try {
                    jjdVarF12.A(1, str);
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF12.Z()) {
                        byte[] blob2 = jjdVarF12.getBlob(0);
                        ln3 ln3Var2 = ln3.b;
                        arrayList4.add(ick.U(blob2));
                    }
                    jjdVarF12.close();
                    return arrayList4;
                } catch (Throwable th4) {
                    jjdVarF12.close();
                    throw th4;
                }
            case 19:
                bjd bjdVar14 = (bjd) obj;
                bjdVar14.getClass();
                jjd jjdVarF13 = bjdVar14.f0("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?");
                try {
                    jjdVarF13.A(1, str);
                    jjdVarF13.Z();
                    return Integer.valueOf(zsk.J(bjdVar14));
                } finally {
                    jjdVarF13.close();
                }
            case 20:
                bjd bjdVar15 = (bjd) obj;
                bjdVar15.getClass();
                jjd jjdVarF14 = bjdVar15.f0("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
                try {
                    jjdVarF14.A(1, str);
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF14.Z()) {
                        arrayList5.add(jjdVarF14.L(0));
                    }
                    jjdVarF14.close();
                    return arrayList5;
                } catch (Throwable th5) {
                    jjdVarF14.close();
                    throw th5;
                }
            default:
                bjd bjdVar16 = (bjd) obj;
                bjdVar16.getClass();
                jjd jjdVarF15 = bjdVar16.f0("DELETE FROM worktag WHERE work_spec_id=?");
                try {
                    jjdVarF15.A(1, str);
                    jjdVarF15.Z();
                    return woiVar;
                } finally {
                    jjdVarF15.close();
                }
        }
    }
}
