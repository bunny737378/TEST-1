package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class iu0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(iu0.class, "notCompletedCount$volatile");
    public final zy3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public iu0(zy3[] zy3VarArr) {
        this.a = zy3VarArr;
        this.notCompletedCount$volatile = zy3VarArr.length;
    }
}
