package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class cjb implements l76 {
    public final View a;

    public cjb(View view) {
        this.a = view;
    }

    @Override // defpackage.l76
    public final void a(int i) {
        int i2 = 16;
        if (!m76.a(i, 16)) {
            i2 = 6;
            if (!m76.a(i, 6)) {
                i2 = 13;
                if (!m76.a(i, 13)) {
                    i2 = 23;
                    if (!m76.a(i, 23)) {
                        i2 = 3;
                        if (!m76.a(i, 3)) {
                            i2 = 0;
                            if (!m76.a(i, 0)) {
                                i2 = 17;
                                if (!m76.a(i, 17)) {
                                    i2 = 27;
                                    if (!m76.a(i, 27)) {
                                        i2 = 26;
                                        if (!m76.a(i, 26)) {
                                            i2 = 9;
                                            if (!m76.a(i, 9)) {
                                                i2 = 22;
                                                if (!m76.a(i, 22)) {
                                                    i2 = 21;
                                                    if (!m76.a(i, 21)) {
                                                        i2 = 1;
                                                        if (!m76.a(i, 1)) {
                                                            i2 = -1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        WeakHashMap weakHashMap = dzi.a;
        int iC = lt4.C(i2);
        if (iC == -1) {
            return;
        }
        this.a.performHapticFeedback(iC);
    }
}
