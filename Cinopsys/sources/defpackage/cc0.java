package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class cc0 implements ac0 {
    private final bc0 appStateMonitor;
    private boolean isRegisteredForAppState = false;
    private bd0 currentAppState = bd0.t;
    private final WeakReference<ac0> appStateCallback = new WeakReference<>(this);

    public cc0(bc0 bc0Var) {
        this.appStateMonitor = bc0Var;
    }

    public bd0 getAppState() {
        return this.currentAppState;
    }

    public WeakReference<ac0> getAppStateCallback() {
        return this.appStateCallback;
    }

    public void incrementTsnsCount(int i) {
        this.appStateMonitor.z.addAndGet(i);
    }

    @Override // defpackage.ac0
    public void onUpdateAppState(bd0 bd0Var) {
        bd0 bd0Var2 = this.currentAppState;
        bd0 bd0Var3 = bd0.t;
        if (bd0Var2 == bd0Var3) {
            this.currentAppState = bd0Var;
        } else {
            if (bd0Var2 == bd0Var || bd0Var == bd0Var3) {
                return;
            }
            this.currentAppState = bd0.w;
        }
    }

    public void registerForAppState() {
        if (this.isRegisteredForAppState) {
            return;
        }
        bc0 bc0Var = this.appStateMonitor;
        this.currentAppState = bc0Var.F;
        WeakReference<ac0> weakReference = this.appStateCallback;
        synchronized (bc0Var.x) {
            bc0Var.x.add(weakReference);
        }
        this.isRegisteredForAppState = true;
    }

    public void unregisterForAppState() {
        if (this.isRegisteredForAppState) {
            bc0 bc0Var = this.appStateMonitor;
            WeakReference<ac0> weakReference = this.appStateCallback;
            synchronized (bc0Var.x) {
                bc0Var.x.remove(weakReference);
            }
            this.isRegisteredForAppState = false;
        }
    }
}
