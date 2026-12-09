package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dcj {
    public static final Set a = ze0.f1(new Integer[]{1, 2, 3, 6});

    public static String a(String str) {
        if (str == null) {
            return "standard";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 732211810) {
            if (iHashCode != 732708342) {
                if (iHashCode == 2005888604 && str.equals("new_episode")) {
                    return "standard";
                }
            } else if (str.equals("new_series")) {
                return "series_premiere";
            }
        } else if (str.equals("new_season")) {
            return "season_premiere";
        }
        return str;
    }
}
