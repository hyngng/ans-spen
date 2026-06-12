package com.kiw6024.airactiontest;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;

public class MainActivity extends AppCompatActivity
{
    public boolean isFeatureEnabled(int type);

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // true일 때 무시, false일 때 키 이벤트 처리
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event)
    {
        switch(keyCode)
        {
            case KeyEvent.KEYCODE_BACK;
                Log.d("KeyUp Event", "뒤로 가기 키 down");
                return true;
        }
        return false;
    }

    @Override
    public boolean onKeyUp(int keyCode, keyEvent event)
    {
        switch (keyCode)
        {
            case KeyEvent.KEYCODE_BACK:
                Log.d("KeyUP Event", "뒤로 가기 키 up");
                return true;
        }
        return false;
    }

    // If an SpenRemote feature is supported on the device

}