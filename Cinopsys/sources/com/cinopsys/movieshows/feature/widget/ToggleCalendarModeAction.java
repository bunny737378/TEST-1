package com.cinopsys.movieshows.feature.widget;

import android.content.Context;
import com.cinopsys.movieshows.CinopsysApp;
import defpackage.ae0;
import defpackage.d26;
import defpackage.ds;
import defpackage.ga0;
import defpackage.hc0;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.jd;
import defpackage.la3;
import defpackage.loh;
import defpackage.px5;
import defpackage.qp3;
import defpackage.sqh;
import defpackage.u7k;
import defpackage.uv1;
import defpackage.v2a;
import defpackage.woi;

/* JADX INFO: loaded from: classes2.dex */
public final class ToggleCalendarModeAction implements jd {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.jd
    public final Object a(Context context, hc0 hc0Var, v2a v2aVar, ja3 ja3Var) {
        loh lohVar;
        u7k u7kVar;
        ae0 ae0Var;
        int i;
        Context context2;
        uv1 uv1Var;
        Context context3;
        if (ja3Var instanceof loh) {
            lohVar = (loh) ja3Var;
            int i2 = lohVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lohVar.B = i2 - Integer.MIN_VALUE;
            } else {
                lohVar = new loh(this, (la3) ja3Var);
            }
        } else {
            lohVar = new loh(this, (la3) ja3Var);
        }
        Object obj = lohVar.z;
        int i3 = lohVar.B;
        jc3 jc3Var = jc3.q;
        if (i3 != 0) {
            if (i3 == 1) {
                i = lohVar.y;
                ae0Var = lohVar.x;
                u7kVar = lohVar.w;
                context2 = lohVar.v;
                d26.N(obj);
            } else {
                if (i3 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = lohVar.y;
                context3 = lohVar.v;
                d26.N(obj);
            }
            sqh.G(context3, i);
            return woi.a;
        }
        d26.N(obj);
        new px5(context);
        if (hc0Var == null) {
            ds.i("This method only accepts App Widget Glance Id");
            return null;
        }
        int i4 = hc0Var.a;
        context.getClass();
        Object applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        u7kVar = (u7k) ((CinopsysApp) ((ga0) applicationContext)).d().a.c0.getValue();
        lohVar.v = context;
        lohVar.w = u7kVar;
        ae0Var = uv1.t;
        lohVar.x = ae0Var;
        lohVar.y = i4;
        lohVar.B = 1;
        Object objA = u7kVar.a(i4, lohVar);
        if (objA != jc3Var) {
            i = i4;
            obj = objA;
            context2 = context;
        }
        return jc3Var;
        ae0Var.getClass();
        int iOrdinal = ae0.i((String) obj).ordinal();
        if (iOrdinal == 0) {
            uv1Var = uv1.v;
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            uv1Var = uv1.u;
        }
        String str = uv1Var.q;
        lohVar.v = context2;
        lohVar.w = null;
        lohVar.x = null;
        lohVar.y = i;
        lohVar.B = 2;
        if (u7kVar.e(i, lohVar, str) != jc3Var) {
            context3 = context2;
            sqh.G(context3, i);
            return woi.a;
        }
        return jc3Var;
    }
}
