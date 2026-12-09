package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b5f implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;

    public /* synthetic */ b5f(String str, byte b) {
        this.q = b;
        this.t = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        final byte b2 = 1;
        final byte b3 = 0;
        woi woiVar = woi.a;
        final String str = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.c("Authorization", str);
                return woiVar;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.d(str, "type", false);
                return woiVar;
            case 2:
                j8e.j((l8e) obj, str);
                return woiVar;
            case 3:
                j8e.j((l8e) obj, str);
                return woiVar;
            case 4:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.j(l8eVar, str);
                return woiVar;
            case 5:
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.j(l8eVar2, str);
                return woiVar;
            case 6:
                l8e l8eVar3 = (l8e) obj;
                l8eVar3.getClass();
                j8e.j(l8eVar3, str);
                return woiVar;
            case 7:
                l8e l8eVar4 = (l8e) obj;
                l8eVar4.getClass();
                j8e.u(l8eVar4, str);
                return woiVar;
            case 8:
                l8e l8eVar5 = (l8e) obj;
                l8eVar5.getClass();
                j8e.j(l8eVar5, str);
                return woiVar;
            case 9:
                l8e l8eVar6 = (l8e) obj;
                l8eVar6.getClass();
                j8e.d(l8eVar6);
                j8e.j(l8eVar6, str);
                return woiVar;
            case 10:
                l8e l8eVar7 = (l8e) obj;
                l8eVar7.getClass();
                j8e.j(l8eVar7, str);
                return woiVar;
            case 11:
                l8e l8eVar8 = (l8e) obj;
                l8eVar8.getClass();
                j8e.j(l8eVar8, str);
                return woiVar;
            case 12:
                l8e l8eVar9 = (l8e) obj;
                l8eVar9.getClass();
                j8e.j(l8eVar9, str);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                l8e l8eVar10 = (l8e) obj;
                l8eVar10.getClass();
                j8e.d(l8eVar10);
                j8e.j(l8eVar10, str);
                return woiVar;
            case 14:
                WorkDatabase workDatabase = (WorkDatabase) obj;
                workDatabase.getClass();
                vbd vbdVar = bdk.A;
                final gdk gdkVarW = workDatabase.w();
                gdkVarW.getClass();
                str.getClass();
                ArrayList arrayListD = vbdVar.d((List) bki.P(gdkVarW.a, true, true, new gt5() { // from class: edk
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) throws Exception {
                        byte b4 = b3;
                        int i = 17;
                        int i2 = 16;
                        int i3 = 15;
                        int i4 = 14;
                        int i5 = 4;
                        int i6 = 3;
                        int i7 = 2;
                        gdk gdkVar = gdkVarW;
                        String str2 = str;
                        switch (b4) {
                            case 0:
                                bjd bjdVar = (bjd) obj2;
                                bjdVar.getClass();
                                jjd jjdVarF0 = bjdVar.f0("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason, worker_class_name FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                                try {
                                    jjdVarF0.A(1, str2);
                                    ve0 ve0Var = new ve0(0);
                                    ve0 ve0Var2 = new ve0(0);
                                    while (jjdVarF0.Z()) {
                                        String strL = jjdVarF0.L(0);
                                        if (!ve0Var.containsKey(strL)) {
                                            ve0Var.put(strL, new ArrayList());
                                        }
                                        String strL2 = jjdVarF0.L(0);
                                        if (!ve0Var2.containsKey(strL2)) {
                                            ve0Var2.put(strL2, new ArrayList());
                                        }
                                    }
                                    jjdVarF0.reset();
                                    gdkVar.b(bjdVar, ve0Var);
                                    gdkVar.a(bjdVar, ve0Var2);
                                    ArrayList arrayList = new ArrayList();
                                    while (jjdVarF0.Z()) {
                                        String strL3 = jjdVarF0.L(0);
                                        dck dckVarR = qgl.R((int) jjdVarF0.getLong(1));
                                        byte[] blob = jjdVarF0.getBlob(2);
                                        ln3 ln3Var = ln3.b;
                                        ln3 ln3VarU = ick.U(blob);
                                        int i8 = (int) jjdVarF0.getLong(3);
                                        int i9 = (int) jjdVarF0.getLong(4);
                                        long j = jjdVarF0.getLong(i4);
                                        long j2 = jjdVarF0.getLong(15);
                                        long j3 = jjdVarF0.getLong(16);
                                        k31 k31VarO = qgl.O((int) jjdVarF0.getLong(17));
                                        long j4 = jjdVarF0.getLong(18);
                                        long j5 = jjdVarF0.getLong(19);
                                        int i10 = (int) jjdVarF0.getLong(20);
                                        long j6 = jjdVarF0.getLong(21);
                                        int i11 = (int) jjdVarF0.getLong(22);
                                        String strL4 = jjdVarF0.L(23);
                                        f63 f63Var = new f63(qgl.o0(jjdVarF0.getBlob(6)), qgl.P((int) jjdVarF0.getLong(5)), ((int) jjdVarF0.getLong(7)) != 0, ((int) jjdVarF0.getLong(8)) != 0, ((int) jjdVarF0.getLong(9)) != 0, ((int) jjdVarF0.getLong(10)) != 0, jjdVarF0.getLong(11), jjdVarF0.getLong(12), qgl.m(jjdVarF0.getBlob(13)));
                                        Object objR = jk8.R(jjdVarF0.L(0), ve0Var);
                                        objR.getClass();
                                        List list = (List) objR;
                                        Object objR2 = jk8.R(jjdVarF0.L(0), ve0Var2);
                                        objR2.getClass();
                                        arrayList.add(new adk(strL3, dckVarR, ln3VarU, j, j2, j3, f63Var, i8, k31VarO, j4, j5, i10, i9, j6, i11, list, strL4, (List) objR2));
                                        i4 = 14;
                                        break;
                                    }
                                    return arrayList;
                                } finally {
                                    jjdVarF0.close();
                                }
                            default:
                                bjd bjdVar2 = (bjd) obj2;
                                bjdVar2.getClass();
                                jjd jjdVarF1 = bjdVar2.f0("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason, worker_class_name FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
                                try {
                                    jjdVarF1.A(1, str2);
                                    ve0 ve0Var3 = new ve0(0);
                                    ve0 ve0Var4 = new ve0(0);
                                    while (jjdVarF1.Z()) {
                                        String strL5 = jjdVarF1.L(0);
                                        if (!ve0Var3.containsKey(strL5)) {
                                            ve0Var3.put(strL5, new ArrayList());
                                        }
                                        String strL6 = jjdVarF1.L(0);
                                        if (!ve0Var4.containsKey(strL6)) {
                                            ve0Var4.put(strL6, new ArrayList());
                                        }
                                    }
                                    jjdVarF1.reset();
                                    gdkVar.b(bjdVar2, ve0Var3);
                                    gdkVar.a(bjdVar2, ve0Var4);
                                    ArrayList arrayList2 = new ArrayList();
                                    while (jjdVarF1.Z()) {
                                        String strL7 = jjdVarF1.L(0);
                                        dck dckVarR2 = qgl.R((int) jjdVarF1.getLong(1));
                                        byte[] blob2 = jjdVarF1.getBlob(i7);
                                        ln3 ln3Var2 = ln3.b;
                                        ln3 ln3VarU2 = ick.U(blob2);
                                        int i12 = (int) jjdVarF1.getLong(i6);
                                        int i13 = (int) jjdVarF1.getLong(i5);
                                        long j7 = jjdVarF1.getLong(14);
                                        long j8 = jjdVarF1.getLong(i3);
                                        long j9 = jjdVarF1.getLong(i2);
                                        k31 k31VarO2 = qgl.O((int) jjdVarF1.getLong(i));
                                        long j10 = jjdVarF1.getLong(18);
                                        long j11 = jjdVarF1.getLong(19);
                                        int i14 = (int) jjdVarF1.getLong(20);
                                        long j12 = jjdVarF1.getLong(21);
                                        int i15 = (int) jjdVarF1.getLong(22);
                                        String strL8 = jjdVarF1.L(23);
                                        f63 f63Var2 = new f63(qgl.o0(jjdVarF1.getBlob(6)), qgl.P((int) jjdVarF1.getLong(5)), ((int) jjdVarF1.getLong(7)) != 0, ((int) jjdVarF1.getLong(8)) != 0, ((int) jjdVarF1.getLong(9)) != 0, ((int) jjdVarF1.getLong(10)) != 0, jjdVarF1.getLong(11), jjdVarF1.getLong(12), qgl.m(jjdVarF1.getBlob(13)));
                                        Object objR3 = jk8.R(jjdVarF1.L(0), ve0Var3);
                                        objR3.getClass();
                                        List list2 = (List) objR3;
                                        Object objR4 = jk8.R(jjdVarF1.L(0), ve0Var4);
                                        objR4.getClass();
                                        arrayList2.add(new adk(strL7, dckVarR2, ln3VarU2, j7, j8, j9, f63Var2, i12, k31VarO2, j10, j11, i14, i13, j12, i15, list2, strL8, (List) objR4));
                                        i = 17;
                                        i2 = 16;
                                        i3 = 15;
                                        i5 = 4;
                                        i6 = 3;
                                        i7 = 2;
                                        break;
                                    }
                                    return arrayList2;
                                } finally {
                                    jjdVarF1.close();
                                }
                        }
                    }
                }));
                arrayListD.getClass();
                return arrayListD;
            case 15:
                WorkDatabase workDatabase2 = (WorkDatabase) obj;
                workDatabase2.getClass();
                vbd vbdVar2 = bdk.A;
                final gdk gdkVarW2 = workDatabase2.w();
                gdkVarW2.getClass();
                str.getClass();
                ArrayList arrayListD2 = vbdVar2.d((List) bki.P(gdkVarW2.a, true, true, new gt5() { // from class: edk
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) throws Exception {
                        byte b4 = b2;
                        int i = 17;
                        int i2 = 16;
                        int i3 = 15;
                        int i4 = 14;
                        int i5 = 4;
                        int i6 = 3;
                        int i7 = 2;
                        gdk gdkVar = gdkVarW2;
                        String str2 = str;
                        switch (b4) {
                            case 0:
                                bjd bjdVar = (bjd) obj2;
                                bjdVar.getClass();
                                jjd jjdVarF0 = bjdVar.f0("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason, worker_class_name FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                                try {
                                    jjdVarF0.A(1, str2);
                                    ve0 ve0Var = new ve0(0);
                                    ve0 ve0Var2 = new ve0(0);
                                    while (jjdVarF0.Z()) {
                                        String strL = jjdVarF0.L(0);
                                        if (!ve0Var.containsKey(strL)) {
                                            ve0Var.put(strL, new ArrayList());
                                        }
                                        String strL2 = jjdVarF0.L(0);
                                        if (!ve0Var2.containsKey(strL2)) {
                                            ve0Var2.put(strL2, new ArrayList());
                                        }
                                    }
                                    jjdVarF0.reset();
                                    gdkVar.b(bjdVar, ve0Var);
                                    gdkVar.a(bjdVar, ve0Var2);
                                    ArrayList arrayList = new ArrayList();
                                    while (jjdVarF0.Z()) {
                                        String strL3 = jjdVarF0.L(0);
                                        dck dckVarR = qgl.R((int) jjdVarF0.getLong(1));
                                        byte[] blob = jjdVarF0.getBlob(2);
                                        ln3 ln3Var = ln3.b;
                                        ln3 ln3VarU = ick.U(blob);
                                        int i8 = (int) jjdVarF0.getLong(3);
                                        int i9 = (int) jjdVarF0.getLong(4);
                                        long j = jjdVarF0.getLong(i4);
                                        long j2 = jjdVarF0.getLong(15);
                                        long j3 = jjdVarF0.getLong(16);
                                        k31 k31VarO = qgl.O((int) jjdVarF0.getLong(17));
                                        long j4 = jjdVarF0.getLong(18);
                                        long j5 = jjdVarF0.getLong(19);
                                        int i10 = (int) jjdVarF0.getLong(20);
                                        long j6 = jjdVarF0.getLong(21);
                                        int i11 = (int) jjdVarF0.getLong(22);
                                        String strL4 = jjdVarF0.L(23);
                                        f63 f63Var = new f63(qgl.o0(jjdVarF0.getBlob(6)), qgl.P((int) jjdVarF0.getLong(5)), ((int) jjdVarF0.getLong(7)) != 0, ((int) jjdVarF0.getLong(8)) != 0, ((int) jjdVarF0.getLong(9)) != 0, ((int) jjdVarF0.getLong(10)) != 0, jjdVarF0.getLong(11), jjdVarF0.getLong(12), qgl.m(jjdVarF0.getBlob(13)));
                                        Object objR = jk8.R(jjdVarF0.L(0), ve0Var);
                                        objR.getClass();
                                        List list = (List) objR;
                                        Object objR2 = jk8.R(jjdVarF0.L(0), ve0Var2);
                                        objR2.getClass();
                                        arrayList.add(new adk(strL3, dckVarR, ln3VarU, j, j2, j3, f63Var, i8, k31VarO, j4, j5, i10, i9, j6, i11, list, strL4, (List) objR2));
                                        i4 = 14;
                                        break;
                                    }
                                    return arrayList;
                                } finally {
                                    jjdVarF0.close();
                                }
                            default:
                                bjd bjdVar2 = (bjd) obj2;
                                bjdVar2.getClass();
                                jjd jjdVarF1 = bjdVar2.f0("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason, worker_class_name FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
                                try {
                                    jjdVarF1.A(1, str2);
                                    ve0 ve0Var3 = new ve0(0);
                                    ve0 ve0Var4 = new ve0(0);
                                    while (jjdVarF1.Z()) {
                                        String strL5 = jjdVarF1.L(0);
                                        if (!ve0Var3.containsKey(strL5)) {
                                            ve0Var3.put(strL5, new ArrayList());
                                        }
                                        String strL6 = jjdVarF1.L(0);
                                        if (!ve0Var4.containsKey(strL6)) {
                                            ve0Var4.put(strL6, new ArrayList());
                                        }
                                    }
                                    jjdVarF1.reset();
                                    gdkVar.b(bjdVar2, ve0Var3);
                                    gdkVar.a(bjdVar2, ve0Var4);
                                    ArrayList arrayList2 = new ArrayList();
                                    while (jjdVarF1.Z()) {
                                        String strL7 = jjdVarF1.L(0);
                                        dck dckVarR2 = qgl.R((int) jjdVarF1.getLong(1));
                                        byte[] blob2 = jjdVarF1.getBlob(i7);
                                        ln3 ln3Var2 = ln3.b;
                                        ln3 ln3VarU2 = ick.U(blob2);
                                        int i12 = (int) jjdVarF1.getLong(i6);
                                        int i13 = (int) jjdVarF1.getLong(i5);
                                        long j7 = jjdVarF1.getLong(14);
                                        long j8 = jjdVarF1.getLong(i3);
                                        long j9 = jjdVarF1.getLong(i2);
                                        k31 k31VarO2 = qgl.O((int) jjdVarF1.getLong(i));
                                        long j10 = jjdVarF1.getLong(18);
                                        long j11 = jjdVarF1.getLong(19);
                                        int i14 = (int) jjdVarF1.getLong(20);
                                        long j12 = jjdVarF1.getLong(21);
                                        int i15 = (int) jjdVarF1.getLong(22);
                                        String strL8 = jjdVarF1.L(23);
                                        f63 f63Var2 = new f63(qgl.o0(jjdVarF1.getBlob(6)), qgl.P((int) jjdVarF1.getLong(5)), ((int) jjdVarF1.getLong(7)) != 0, ((int) jjdVarF1.getLong(8)) != 0, ((int) jjdVarF1.getLong(9)) != 0, ((int) jjdVarF1.getLong(10)) != 0, jjdVarF1.getLong(11), jjdVarF1.getLong(12), qgl.m(jjdVarF1.getBlob(13)));
                                        Object objR3 = jk8.R(jjdVarF1.L(0), ve0Var3);
                                        objR3.getClass();
                                        List list2 = (List) objR3;
                                        Object objR4 = jk8.R(jjdVarF1.L(0), ve0Var4);
                                        objR4.getClass();
                                        arrayList2.add(new adk(strL7, dckVarR2, ln3VarU2, j7, j8, j9, f63Var2, i12, k31VarO2, j10, j11, i14, i13, j12, i15, list2, strL8, (List) objR4));
                                        i = 17;
                                        i2 = 16;
                                        i3 = 15;
                                        i5 = 4;
                                        i6 = 3;
                                        i7 = 2;
                                        break;
                                    }
                                    return arrayList2;
                                } finally {
                                    jjdVarF1.close();
                                }
                        }
                    }
                }));
                arrayListD2.getClass();
                return arrayListD2;
            case 16:
                String str2 = (String) obj;
                str2.getClass();
                if (xcg.X0(str2)) {
                    return str2.length() >= str.length() ? str2 : str;
                }
                return str.concat(str2);
            case 17:
                l8e l8eVar11 = (l8e) obj;
                l8eVar11.getClass();
                j8e.j(l8eVar11, str);
                return woiVar;
            case 18:
                hd7[] hd7VarArr = j8e.a;
                ((l8e) obj).b(i8e.Q, str);
                return woiVar;
            case 19:
                l8e l8eVar12 = (l8e) obj;
                j8e.x(l8eVar12);
                j8e.j(l8eVar12, str);
                return woiVar;
            case 20:
                l8e l8eVar13 = (l8e) obj;
                j8e.r(l8eVar13, 3);
                j8e.j(l8eVar13, str);
                return woiVar;
            case 21:
                j8e.j((l8e) obj, str);
                return woiVar;
            case 22:
                j8e.j((l8e) obj, str);
                return woiVar;
            case 23:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.e(str, "language", false);
                return woiVar;
            case 24:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.e(str, "language", false);
                return woiVar;
            case 25:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.e(str, "watch_region", false);
                return woiVar;
            case 26:
                kad kadVar6 = (kad) obj;
                kadVar6.getClass();
                kadVar6.e(str, "watch_region", false);
                return woiVar;
            case 27:
                l8e l8eVar14 = (l8e) obj;
                j8e.o(l8eVar14, 1);
                j8e.p(l8eVar14, str);
                return woiVar;
            case 28:
                kad kadVar7 = (kad) obj;
                kadVar7.getClass();
                kadVar7.c("Authorization", str);
                kadVar7.c("trakt-api-version", "2");
                kadVar7.c("trakt-api-key", "63e1b6124746c9cb7510327722ea48579f667417641b37802b217ab7b142896e");
                return woiVar;
            default:
                kad kadVar8 = (kad) obj;
                kadVar8.getClass();
                kadVar8.d(str, "id", false);
                kadVar8.e("images", "extended", false);
                return woiVar;
        }
    }
}
