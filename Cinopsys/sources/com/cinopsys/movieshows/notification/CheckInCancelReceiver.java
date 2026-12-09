package com.cinopsys.movieshows.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.cinopsys.movieshows.CinopsysApp;
import defpackage.ay3;
import defpackage.bv3;
import defpackage.c0;
import defpackage.d82;
import defpackage.da3;
import defpackage.gx3;
import defpackage.i53;
import defpackage.ja3;
import defpackage.jn4;
import defpackage.ufg;
import defpackage.xc4;

/* JADX INFO: loaded from: classes2.dex */
public final class CheckInCancelReceiver extends BroadcastReceiver {
    public d82 a;
    public final da3 b;

    public CheckInCancelReceiver() {
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        this.b = bv3.a(i53.G(ufgVarQ, gx3.u));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        d82 d82Var = (d82) ((CinopsysApp) applicationContext).d().R1.getValue();
        d82Var.getClass();
        this.a = d82Var;
        i53.A(this.b, null, null, new c0((Object) this, (Object) context.getApplicationContext(), (Object) goAsync(), (ja3) null, (byte) 19), 3);
    }
}
