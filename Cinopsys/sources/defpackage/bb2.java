package defpackage;

import com.cinopsys.movieshows.CinopsysApp;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bb2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ CinopsysApp t;

    public /* synthetic */ bb2(CinopsysApp cinopsysApp, byte b) {
        this.q = b;
        this.t = cinopsysApp;
    }

    @Override // defpackage.et5
    public final Object b() {
        File file;
        int iT0;
        byte b = this.q;
        CinopsysApp cinopsysApp = this.t;
        switch (b) {
            case 0:
                int i = CinopsysApp.J;
                return new fa0(cinopsysApp);
            default:
                int i2 = CinopsysApp.J;
                wc7 wc7Var = mb5.q;
                File cacheDir = cinopsysApp.getCacheDir();
                cacheDir.getClass();
                File file2 = new File("image_cache");
                String path = file2.getPath();
                path.getClass();
                char c = File.separatorChar;
                int length = 0;
                int iT1 = xcg.T0(path, c, 0, 4);
                if (iT1 == 0) {
                    if (path.length() <= 1 || path.charAt(1) != c || (iT0 = xcg.T0(path, c, 2, 4)) < 0) {
                        length = 1;
                    } else {
                        int iT2 = xcg.T0(path, c, iT0 + 1, 4);
                        length = iT2 >= 0 ? iT2 + 1 : path.length();
                    }
                } else if (iT1 > 0 && path.charAt(iT1 - 1) == ':') {
                    length = iT1 + 1;
                } else if (iT1 == -1 && xcg.P0(path, ':')) {
                    length = path.length();
                }
                if (length <= 0) {
                    String string = cacheDir.toString();
                    string.getClass();
                    if (string.length() == 0 || xcg.P0(string, c)) {
                        file = new File(string + file2);
                    } else {
                        file = new File(string + c + file2);
                    }
                    file2 = file;
                }
                String str = p6b.t;
                return new xyc(262144000L, wc7Var, bg2.o(file2));
        }
    }
}
