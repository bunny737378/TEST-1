package defpackage;

import android.os.Bundle;
import android.os.IInterface;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jbl extends vhk implements IInterface {
    public final mu5 g;
    public final jyg h;
    public final /* synthetic */ sdl i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbl(sdl sdlVar, mu5 mu5Var, jyg jygVar) {
        super((byte) 3);
        this.i = sdlVar;
        attachInterface(this, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
        this.g = mu5Var;
        this.h = jygVar;
    }

    public void M(Bundle bundle) {
        this.i.a.c(this.h);
        this.g.f("onRequestInfo", new Object[0]);
    }

    public void y(Bundle bundle) {
        this.i.a.c(this.h);
        this.g.f("onCompleteUpdate", new Object[0]);
    }
}
