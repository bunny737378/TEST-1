package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xa implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;

    public /* synthetic */ xa(long j, byte b) {
        this.q = b;
        this.t = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        byte b = this.q;
        long j = 0;
        long j2 = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                xpc xpcVarX = pp6.x(new k3b[]{new k3b(Float.valueOf(0.0f), new wl2(wl2.c(0.22f, j2))), new k3b(Float.valueOf(0.22f), new wl2(wl2.c(0.22f, j2))), new k3b(Float.valueOf(0.92f), new wl2(j))}, 0L, 0.0f, 14);
                for (int i = 0; i < 12; i++) {
                    ph4Var.f1(xpcVarX, (i * 360.0f) / 12.0f, ph4.m0(ph4Var.i(), 0L));
                }
                return woiVar;
            case 1:
                ku1 ku1Var = (ku1) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ku1Var.q.i() >> 32)) / 2.0f;
                return ku1Var.c(new za(fIntBitsToFloat, (Object) k2g.y(ku1Var, fIntBitsToFloat), (Object) new yi1(5, j2), (byte) 1));
            case 2:
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                float fY0 = ph4Var2.y0(3.0f);
                ph4.X0(ph4Var2, this.t, (ysf.b(ph4Var2.i()) - fY0) / 2.0f, 0L, 0.0f, new gdg(fY0, 0.0f, 0, 0, null, 30), 0, 108);
                return woiVar;
            case 3:
                ((l8e) obj).b(l7e.a, new k7e(y66.q, this.t, j7e.t, true));
                return woiVar;
            case 4:
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                ei7Var.a();
                long jC = wl2.c(0.5f, j2);
                oy1 oy1Var = ei7Var.q;
                ph4.x(ei7Var, jC, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)))) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oy1Var.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)))) & 4294967295L), ei7Var.y0(1.0f), 0, null, 0.0f, 496);
                return woiVar;
            case 5:
                return Boolean.valueOf(((float) (j2 - ((s95) obj).b)) / 1.0E9f > 0.9f);
            case 6:
                sa9 sa9Var = (sa9) obj;
                sa9Var.getClass();
                return sa9Var.I(j2);
            case 7:
                sa9 sa9Var2 = (sa9) obj;
                sa9Var2.getClass();
                return sa9Var2.I(j2);
            case 8:
                z76 z76Var = (z76) obj;
                z76Var.getClass();
                z76Var.a(j2);
                long jC2 = wl2.c(0.8f, j2);
                if (jC2 == 16) {
                    ds.i("color must be specified");
                    return null;
                }
                z76Var.e = ql2.y1(bn1.N(new wbh(jC2)));
                z76Var.b(g86.b);
                z76Var.c(0.0f);
                return woiVar;
            case 9:
                ((t3a) obj).e(bb6.b, Long.valueOf(j2));
                return null;
            case 10:
            case 12:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
            case 14:
            case 15:
            case 26:
                ee6.p((kad) obj, j2, "id", false);
                return woiVar;
            case 11:
                kad kadVar = (kad) obj;
                ee6.p(kadVar, j2, "id", false);
                kadVar.e(cg5.g(30, kadVar, "limit", false, 0), "offset", false);
                return woiVar;
            case 16:
            case 27:
                ee6.p((kad) obj, j2, "id", false);
                return woiVar;
            case 17:
                ei7 ei7Var2 = (ei7) obj;
                ei7Var2.getClass();
                ei7Var2.a();
                List listO = bn1.O(new wl2(j), new wl2(j2));
                oy1 oy1Var2 = ei7Var2.q;
                ph4.U0(ei7Var2, new fv7(listO, null, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oy1Var2.i() & 4294967295L)) * 0.6f)) & 4294967295L, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oy1Var2.i() & 4294967295L)))) & 4294967295L), 0L, 0L, 0.0f, null, 0, 126);
                return woiVar;
            case 18:
                ph4 ph4Var3 = (ph4) obj;
                ph4Var3.getClass();
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var3.i() & 4294967295L)) / 2.0f;
                ph4.x(ph4Var3, this.t, ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var3.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), 4.5f, 0, u6e.x(new float[]{13.5f, 9.0f}), 0.0f, 464);
                return woiVar;
            case 19:
                ph4 ph4Var4 = (ph4) obj;
                ph4Var4.getClass();
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ph4Var4.i() & 4294967295L)) / 2.0f;
                ph4.x(ph4Var4, this.t, 4616189618054758400L | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var4.i() >> 32)) - 2.25f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L), 4.5f, 1, u6e.x(new float[]{0.01f, 9.0f}), 0.0f, 448);
                return woiVar;
            case 20:
                ph4 ph4Var5 = (ph4) obj;
                ph4Var5.getClass();
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (ph4Var5.i() >> 32)) / 24.0f;
                ew ewVarA = hw.a();
                int i2 = 0;
                for (Object obj2 : fke.b) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    k3b k3bVar = (k3b) obj2;
                    float fFloatValue = ((Number) k3bVar.q).floatValue() * fIntBitsToFloat4;
                    float fFloatValue2 = ((Number) k3bVar.t).floatValue() * fIntBitsToFloat4;
                    if (i2 == 0) {
                        ewVarA.j(fFloatValue, fFloatValue2);
                    } else {
                        ewVarA.i(fFloatValue, fFloatValue2);
                    }
                    i2 = i3;
                }
                ewVarA.f();
                ph4.d1(ph4Var5, ewVarA, this.t, 0.0f, null, 60);
                return woiVar;
            case 21:
                ee6.p((kad) obj, j2, "listId", false);
                return woiVar;
            case 22:
                xcd xcdVar = (xcd) obj;
                xcdVar.o(Float.intBitsToFloat((int) (j2 >> 32)));
                xcdVar.p(Float.intBitsToFloat((int) (j2 & 4294967295L)));
                xcdVar.v(v7h.I(0.0f, 0.0f));
                return woiVar;
            case 23:
                ph4 ph4Var6 = (ph4) obj;
                ph4Var6.getClass();
                float fY1 = ph4Var6.y0(2.0f) / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fY1)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L);
                float f = fY1 * 2.0f;
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(ysf.b(ph4Var6.i()) - f)) << 32) | (((long) Float.floatToRawIntBits(ysf.b(ph4Var6.i()) - f)) & 4294967295L);
                float fB = ysf.b(ph4Var6.i()) * 0.28f;
                ph4.H(ph4Var6, this.t, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L), new gdg(ph4Var6.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                return woiVar;
            case 24:
                ph4 ph4Var7 = (ph4) obj;
                ph4Var7.getClass();
                float fY2 = ph4Var7.y0(16.0f);
                ph4.H(ph4Var7, this.t, 0L, 0L, (((long) Float.floatToRawIntBits(fY2)) << 32) | (((long) Float.floatToRawIntBits(fY2)) & 4294967295L), new gdg(ph4Var7.y0(1.5f), 0.0f, 0, 0, u6e.x(new float[]{14.0f, 9.0f}), 14), 0.0f, 230);
                return woiVar;
            case 25:
                ph4 ph4Var8 = (ph4) obj;
                ph4Var8.getClass();
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (ph4Var8.i() & 4294967295L)) / 2.0f;
                ph4.x(ph4Var8, this.t, 4773815605012725760L | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var8.i() >> 32)) - 48.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L), 4.5f, 0, u6e.x(new float[]{13.5f, 9.0f}), 0.0f, 464);
                return woiVar;
            default:
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
                try {
                    jjdVarF0.e(1, j2);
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
                        int i4 = iP13;
                        int i5 = iP14;
                        dck dckVarR = qgl.R((int) jjdVarF0.getLong(iP2));
                        String strL2 = jjdVarF0.L(iP3);
                        String strL3 = jjdVarF0.L(iP4);
                        byte[] blob = jjdVarF0.getBlob(iP5);
                        ln3 ln3Var = ln3.b;
                        ln3 ln3VarU = ick.U(blob);
                        ln3 ln3VarU2 = ick.U(jjdVarF0.getBlob(iP6));
                        long j3 = jjdVarF0.getLong(iP7);
                        long j4 = jjdVarF0.getLong(iP8);
                        long j5 = jjdVarF0.getLong(iP9);
                        int i6 = (int) jjdVarF0.getLong(iP10);
                        int i7 = iP2;
                        int i8 = iP3;
                        k31 k31VarO = qgl.O((int) jjdVarF0.getLong(iP11));
                        long j6 = jjdVarF0.getLong(iP12);
                        long j7 = jjdVarF0.getLong(i4);
                        long j8 = jjdVarF0.getLong(i5);
                        int i9 = iP;
                        int i10 = iP15;
                        long j9 = jjdVarF0.getLong(i10);
                        iP15 = i10;
                        int i11 = iP16;
                        boolean z = ((int) jjdVarF0.getLong(i11)) != 0;
                        int i12 = iP17;
                        int i13 = iP4;
                        hua huaVarQ = qgl.Q((int) jjdVarF0.getLong(i12));
                        int i14 = iP18;
                        int i15 = iP5;
                        int i16 = (int) jjdVarF0.getLong(i14);
                        int i17 = iP19;
                        int i18 = (int) jjdVarF0.getLong(i17);
                        int i19 = iP20;
                        long j10 = jjdVarF0.getLong(i19);
                        int i20 = iP21;
                        int i21 = (int) jjdVarF0.getLong(i20);
                        int i22 = iP22;
                        int i23 = (int) jjdVarF0.getLong(i22);
                        int i24 = iP23;
                        String strL4 = jjdVarF0.isNull(i24) ? null : jjdVarF0.L(i24);
                        int i25 = iP24;
                        Integer numValueOf = jjdVarF0.isNull(i25) ? null : Integer.valueOf((int) jjdVarF0.getLong(i25));
                        Boolean boolValueOf = numValueOf != null ? Boolean.valueOf(numValueOf.intValue() != 0) : null;
                        int i26 = iP25;
                        taa taaVarP = qgl.P((int) jjdVarF0.getLong(i26));
                        int i27 = iP26;
                        eaa eaaVarO0 = qgl.o0(jjdVarF0.getBlob(i27));
                        iP25 = i26;
                        iP26 = i27;
                        int i28 = iP27;
                        boolean z2 = ((int) jjdVarF0.getLong(i28)) != 0;
                        iP27 = i28;
                        int i29 = iP28;
                        boolean z3 = ((int) jjdVarF0.getLong(i29)) != 0;
                        int i30 = iP29;
                        boolean z4 = ((int) jjdVarF0.getLong(i30)) != 0;
                        iP29 = i30;
                        int i31 = iP30;
                        int i32 = iP31;
                        int i33 = iP32;
                        int i34 = iP33;
                        arrayList.add(new bdk(strL, dckVarR, strL2, strL3, ln3VarU, ln3VarU2, j3, j4, j5, new f63(eaaVarO0, taaVarP, z2, z3, z4, ((int) jjdVarF0.getLong(i31)) != 0, jjdVarF0.getLong(i32), jjdVarF0.getLong(i33), qgl.m(jjdVarF0.getBlob(i34))), i6, k31VarO, j6, j7, j8, j9, z, huaVarQ, i16, i18, j10, i21, i23, strL4, boolValueOf));
                        iP30 = i31;
                        iP4 = i13;
                        iP17 = i12;
                        iP19 = i17;
                        iP22 = i22;
                        iP24 = i25;
                        iP33 = i34;
                        iP31 = i32;
                        iP32 = i33;
                        iP2 = i7;
                        iP = i9;
                        iP13 = i4;
                        iP3 = i8;
                        iP14 = i5;
                        iP16 = i11;
                        iP20 = i19;
                        iP21 = i20;
                        iP23 = i24;
                        iP28 = i29;
                        iP5 = i15;
                        iP18 = i14;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
        }
    }
}
