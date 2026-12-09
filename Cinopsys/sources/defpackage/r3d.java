package defpackage;

import com.google.firebase.perf.config.RemoteConfigManager;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r3d implements zoa, noa {
    public final /* synthetic */ RemoteConfigManager q;

    public /* synthetic */ r3d(RemoteConfigManager remoteConfigManager) {
        this.q = remoteConfigManager;
    }

    @Override // defpackage.zoa
    public final void d(Object obj) {
        this.q.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$0((Boolean) obj);
    }

    @Override // defpackage.noa
    public final void p(Exception exc) {
        this.q.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$1(exc);
    }
}
