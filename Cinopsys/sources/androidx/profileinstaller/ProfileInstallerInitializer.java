package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import defpackage.b17;
import defpackage.bg2;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b17 {
    @Override // defpackage.b17
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.b17
    public final Object b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this) { // from class: mvb
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                (Build.VERSION.SDK_INT >= 28 ? n50.d(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new nvb(applicationContext, (byte) 0), new Random().nextInt(1000) + 5000);
            }
        });
        return new bg2((byte) 23);
    }
}
