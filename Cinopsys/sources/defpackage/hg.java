package defpackage;

import android.app.ActivityOptions;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class hg extends hoe {
    public final ActivityOptions F;

    public hg(ActivityOptions activityOptions) {
        this.F = activityOptions;
    }

    public final hg b0(int i) {
        int i2 = Build.VERSION.SDK_INT;
        ActivityOptions activityOptions = this.F;
        if (i2 >= 34) {
            activityOptions.setPendingIntentBackgroundActivityStartMode(i);
            return this;
        }
        if (i2 >= 33) {
            activityOptions.setPendingIntentBackgroundActivityLaunchAllowed(i != 2);
        }
        return this;
    }

    public final Bundle c0() {
        return this.F.toBundle();
    }
}
