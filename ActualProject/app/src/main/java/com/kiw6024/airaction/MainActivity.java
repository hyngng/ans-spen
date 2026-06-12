package com.kiw6024.airaction;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sample_activity1_layout); //activity_main
        mScrollView = (ScrollView) findViewById(R.id.scroll_view);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_PAGE_DOWN) {
            mScrollView.smoothScrollBy(0, 500);
        } else if (keyCode == KeyEvent.KEYCODE_PAGE_UP) {
            mScrollView.smoothScrollBy(0, -500);
        }
        return super.onKeyDown(keyCode, event);
    }

    // 메인 코드??
    SpenUnitManager mSpenUnitManager = null;

    SpenRemote spenRemote = SpenRemote.getInstance();

    if (!spenRemote.isConnected()) {
        spenRemote.connect(getContext(),
            new SpenRemote.ConnectionResultCallback() {
                @Override
                public void onSuccess(SpenUnitManager manager)
                {
                    mSpenUnitManager = manager;
                }

                @Override
                public void onFailure(int error)
                {
                    //...
                }
            });
    }
}