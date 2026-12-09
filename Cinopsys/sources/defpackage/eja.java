package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class eja {
    public static final List a;

    static {
        Integer numValueOf = Integer.valueOf(R.string.settings_section_notifications);
        Integer numValueOf2 = Integer.valueOf(R.string.settings_push_notifications_desc);
        Integer numValueOf3 = Integer.valueOf(R.array.settings_keywords_notifications);
        cz2 cz2Var = wpa.A;
        gce gceVar = gce.O;
        tge tgeVar = tge.A;
        a = bn1.O(new fce(numValueOf, null, bn1.O(q6e.y(gceVar, tgeVar, R.string.settings_push_notifications, numValueOf2, numValueOf3, null, null, cz2Var, 96), q6e.y(gce.Q, tgeVar, R.string.settings_exact_alarms_title, Integer.valueOf(R.string.settings_exact_alarms_desc), null, null, null, wpa.B, 112), q6e.y(gce.R, tgeVar, R.string.settings_battery_usage_title, Integer.valueOf(R.string.settings_battery_usage_desc), null, null, null, wpa.C, 112))), new fce(Integer.valueOf(R.string.notification_settings_section_releases), null, bn1.O(q6e.y(gce.S, tgeVar, R.string.settings_notification_upcoming_movies_title, Integer.valueOf(R.string.settings_notification_upcoming_movies_desc), Integer.valueOf(R.array.settings_keywords_upcoming_movies), null, null, wpa.D, 96), q6e.y(gce.T, tgeVar, R.string.settings_notification_upcoming_episodes_title, Integer.valueOf(R.string.settings_notification_upcoming_episodes_desc), Integer.valueOf(R.array.settings_keywords_upcoming_episodes), null, null, wpa.E, 96), q6e.y(gce.U, tgeVar, R.string.settings_notification_on_hold_title, Integer.valueOf(R.string.settings_notification_on_hold_desc), Integer.valueOf(R.array.settings_keywords_on_hold_notifications), null, null, wpa.F, 96), q6e.y(gce.P, tgeVar, R.string.settings_when_to_notify, null, Integer.valueOf(R.array.settings_keywords_notification_timing), null, null, wpa.G, 104))), new fce(Integer.valueOf(R.string.notification_settings_section_availability), null, bn1.O(q6e.y(gce.V, tgeVar, R.string.settings_notify_my_services_title, Integer.valueOf(R.string.settings_notify_my_services_desc), Integer.valueOf(R.array.settings_keywords_notify_services), null, null, wpa.H, 96), q6e.y(gce.W, tgeVar, R.string.settings_my_streaming_services, null, Integer.valueOf(R.array.settings_keywords_streaming_services), null, null, wpa.I, 104), q6e.y(gce.X, tgeVar, R.string.settings_notify_digital_title, Integer.valueOf(R.string.settings_notify_digital_desc), Integer.valueOf(R.array.settings_keywords_notify_digital), null, null, wpa.J, 96))), new fce(Integer.valueOf(R.string.notification_settings_section_people), null, bn1.O(q6e.y(gce.Z, tgeVar, R.string.settings_notify_person_skip_tracked_title, Integer.valueOf(R.string.settings_notify_person_skip_tracked_desc), Integer.valueOf(R.array.settings_keywords_notify_person_skip_tracked), null, null, wpa.K, 96), q6e.y(gce.a0, tgeVar, R.string.settings_notify_person_skip_self_title, Integer.valueOf(R.string.settings_notify_person_skip_self_desc), Integer.valueOf(R.array.settings_keywords_notify_person_skip_self), null, null, wpa.L, 96))), new fce(Integer.valueOf(R.string.notification_settings_section_now_playing), null, bn1.N(q6e.y(gce.Y, tgeVar, R.string.settings_notification_now_playing_title, Integer.valueOf(R.string.settings_notification_now_playing_desc), Integer.valueOf(R.array.settings_keywords_now_playing), null, null, wpa.M, 96))));
    }
}
