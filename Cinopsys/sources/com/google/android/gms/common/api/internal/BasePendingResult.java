package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import defpackage.ecd;
import defpackage.m35;
import defpackage.pd1;
import defpackage.thk;
import defpackage.ual;
import defpackage.zhk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePendingResult<R extends ecd> {
    public static final m35 j = new m35((byte) 2);
    public ecd e;
    public Status f;
    public volatile boolean g;
    public boolean h;
    public final Object a = new Object();
    public final CountDownLatch b = new CountDownLatch(1);
    public final ArrayList c = new ArrayList();
    public final AtomicReference d = new AtomicReference();
    public boolean i = false;

    public BasePendingResult(zhk zhkVar) {
        new pd1(zhkVar != null ? zhkVar.a.f : Looper.getMainLooper(), (byte) 0);
        new WeakReference(zhkVar);
    }

    public final void a(thk thkVar) {
        synchronized (this.a) {
            if (d()) {
                thkVar.a(this.f);
            } else {
                this.c.add(thkVar);
            }
        }
    }

    public final void c(Status status) {
        synchronized (this.a) {
            if (!d()) {
                e(b(status));
                this.h = true;
            }
        }
    }

    public final boolean d() {
        return this.b.getCount() == 0;
    }

    public final void e(ecd ecdVar) {
        synchronized (this.a) {
            if (this.h) {
                return;
            }
            d();
            ual.r("Results have already been set", !d());
            ual.r("Result has already been consumed", !this.g);
            this.e = ecdVar;
            this.f = ecdVar.b();
            this.b.countDown();
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((thk) arrayList.get(i)).a(this.f);
            }
            arrayList.clear();
        }
    }

    public final void f() {
        boolean z = true;
        if (!this.i && !((Boolean) j.get()).booleanValue()) {
            z = false;
        }
        this.i = z;
    }

    public /* bridge */ /* synthetic */ ecd b(Status status) {
        return status;
    }
}
