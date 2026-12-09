package com.cinopsys.movieshows.data.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.ae0;
import defpackage.bv3;
import defpackage.c46;
import defpackage.d26;
import defpackage.ds;
import defpackage.ef8;
import defpackage.ej4;
import defpackage.fj4;
import defpackage.g71;
import defpackage.gj4;
import defpackage.iqh;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.k62;
import defpackage.l6;
import defpackage.la3;
import defpackage.m12;
import defpackage.n61;
import defpackage.un;

/* JADX INFO: loaded from: classes.dex */
public final class DriveBackupWorker extends CoroutineWorker {
    public static final ef8 j;
    public final c46 g;
    public final g71 h;
    public final n61 i;

    static {
        new ae0((byte) 23);
        j = new ef8("DriveBackupWorker");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveBackupWorker(Context context, WorkerParameters workerParameters, c46 c46Var, g71 g71Var, n61 n61Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        c46Var.getClass();
        g71Var.getClass();
        n61Var.getClass();
        this.g = c46Var;
        this.h = g71Var;
        this.i = n61Var;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object c(ja3 ja3Var) {
        WorkerParameters workerParameters = this.b;
        ja3 ja3Var2 = null;
        byte b = 0;
        return new iqh(new gj4(this, ja3Var2, b), new un(this), new gj4(this, ja3Var2, (byte) 1), new gj4(this, ja3Var2, (byte) 2), new l6(this, ja3Var2, (byte) 12), new m12(this, workerParameters.c.contains("drive_backup_catch_up") ? "drive_backup_catch_up_follow_up" : "drive_backup_catch_up", (byte) 15), new ej4(this, b)).c(workerParameters.d, (la3) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(ja3 ja3Var) {
        fj4 fj4Var;
        if (ja3Var instanceof fj4) {
            fj4Var = (fj4) ja3Var;
            int i = fj4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fj4Var.x = i - Integer.MIN_VALUE;
            } else {
                fj4Var = new fj4(this, ja3Var);
            }
        } else {
            fj4Var = new fj4(this, ja3Var);
        }
        Object objW = fj4Var.v;
        int i2 = fj4Var.x;
        ja3 ja3Var2 = null;
        if (i2 == 0) {
            d26.N(objW);
            k62 k62Var = new k62(this, ja3Var2, (byte) 2);
            fj4Var.x = 1;
            objW = bv3.W(300000L, k62Var, fj4Var);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objW);
        }
        Boolean bool = (Boolean) objW;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
